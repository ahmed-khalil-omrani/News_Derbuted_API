import { useState } from "react";

export default function LanguageSelector({
  selectedLanguage,
  setSelectedLanguage,
}) {
  return (
    <label>
      Country&nbsp;
      <select
        style={{ backgroundColor: "#adb5bd" }}
        value={selectedLanguage}
        onChange={(e) => setSelectedLanguage(e.target.value)}
      >
        <option value="en">EN</option>
        <option value="fr">🇫🇷</option>
        <option value="de">🇩🇪</option>
      </select>
    </label>
  );
}
