import { defineConfig } from "vite";
import react from "@vitejs/plugin-react";
import { viteSingleFile } from "vite-plugin-singlefile";

// A separate build target that inlines everything (JS, CSS, and every
// image asset, regardless of size) into one self-contained index.html —
// for publishing as a Claude Artifact, which requires a single file with
// no external requests other than Google Fonts.
export default defineConfig({
  plugins: [react(), viteSingleFile()],
  build: {
    outDir: "dist-artifact",
    assetsInlineLimit: Number.MAX_SAFE_INTEGER,
    cssCodeSplit: false,
    emptyOutDir: true,
  },
});
