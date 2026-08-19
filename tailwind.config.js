/** @type {import('tailwindcss').Config} */
module.exports = {
  content: [
    "./src/main/resources/templates/**/*.{html,htm}",
    "./src/main/resources/static/**/*.{html,js}",
    "./**/*.{html,htm}"	
  ],
  theme: {
    extend: {},
  },
  plugins: [],
}