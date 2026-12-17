import { defineConfig } from '@playwright/test';

export default defineConfig({
  testDir: './e2e',
  reporter: 'html',

  use: {
    baseURL: 'http://localhost:4200',
    browserName: 'chromium',
    headless: false,
    launchOptions: {
      slowMo: 700
    },
    screenshot: 'only-on-failure',
    trace: 'retain-on-failure'
  }
});
