import { test, expect } from '@playwright/test';

test('Student form validation', async ({ page }) => {

  await page.goto('/');

  await page.getByRole('link', {
    name: 'Add Students'
  }).click();

  const name = page.getByLabel('Name', { exact: true });
  const email = page.getByLabel('Email', { exact: true });
  const submit = page.getByRole('button', { name: 'Submit' });

  await expect(name).toBeVisible();
  await expect(email).toBeVisible();

  await expect(submit).toBeDisabled();

  await name.fill('Anna');
  await email.fill('anna@tbz.ch');

  await expect(submit).toBeEnabled();
});

test('Create and display student', async ({ page }) => {

  // This part was done with the Help of AI
  const email = `luca-${Date.now()}@tbz.ch`;

  await page.goto('/');

  await page.getByRole('link', {
    name: 'Add Students'
  }).click();

  // This part was done with the Help of AI
  await page.getByLabel('Name', { exact: true }).fill('Luca');
  await page.getByLabel('Email', { exact: true }).fill(email);

  await page.getByRole('button', {
    name: 'Submit'
  }).click();

  // This part was done with the Help of AI
  await expect(page).toHaveURL(/\/students$/);

  const row = page.getByRole('row').filter({
    hasText: email
  });

  await expect(row).toBeVisible();
  await expect(row).toContainText('Luca');
});
