import { expect, test } from './fixtures';
import {
  getButtonCssCoords,
  readGameTelemetry,
  waitForTelemetry,
} from './support';

async function clickButton(page: import('@playwright/test').Page, id: string): Promise<void> {
  const ready = await waitForTelemetry(page, 15_000, (state) =>
    state.buttons.some((button) => button.id === id));
  expect(ready, `the current screen must expose "${id}"`).not.toBeNull();
  const coords = await getButtonCssCoords(page, id);
  expect(coords, `"${id}" must have a clickable hitbox`).not.toBeNull();
  await page.mouse.move(coords!.cssX, coords!.cssY);
  await page.waitForTimeout(100);
  await page.mouse.click(coords!.cssX, coords!.cssY);
}

test.describe('Jester Client menus', () => {
  test('branded title menu routes account placeholders, friends and options', async ({ clientPage }) => {
    const title = await waitForTelemetry(clientPage, 30_000, (state) =>
      state.screen.includes('TitleScreen'));
    expect(title, 'the client should reach the Jester title screen').not.toBeNull();
    const titleIds = title!.buttons.map((button) => button.id);
    for (const id of ['singleplayer', 'multiplayer', 'friends', 'signin', 'signup', 'options', 'quitgame']) {
      expect(titleIds, `Jester title menu must expose "${id}"`).toContain(id);
    }

    for (const id of ['friends', 'signin', 'signup']) {
      await clickButton(clientPage, id);
      const info = await waitForTelemetry(clientPage, 10_000, (state) =>
        state.screen.includes('JesterInfoScreen'));
      expect(info, `"${id}" should open its honest service-unavailable screen`).not.toBeNull();
      expect(info!.buttons.map((button) => button.id)).toContain('back');
      await clickButton(clientPage, 'back');
      const backAtTitle = await waitForTelemetry(clientPage, 10_000, (state) =>
        state.screen.includes('TitleScreen'));
      expect(backAtTitle, 'Back should return to the title menu').not.toBeNull();
    }

    await clickButton(clientPage, 'options');
    const options = await waitForTelemetry(clientPage, 10_000, (state) =>
      state.screen.includes('OptionsScreen'));
    expect(options, 'Options should open the settings screen').not.toBeNull();
    expect(options!.buttons.map((button) => button.id)).toContain('done');
    await clickButton(clientPage, 'done');
    const returned = await waitForTelemetry(clientPage, 10_000, (state) =>
      state.screen.includes('TitleScreen'));
    expect(returned, 'Done should return to the title menu').not.toBeNull();
    expect(await readGameTelemetry(clientPage), 'the telemetry bridge should remain available').not.toBeNull();
  });
});
