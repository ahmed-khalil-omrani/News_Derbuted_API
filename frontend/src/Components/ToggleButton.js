export function ToggleButton({ isOpen, onOpen }) {
  function handleClick() {
    onOpen((open) => !open);
  }
  return (
    <button className="btn-toggle" onClick={handleClick}>
      {isOpen ? "–" : "+"}
    </button>
  );
}
