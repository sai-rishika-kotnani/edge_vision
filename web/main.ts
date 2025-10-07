const img = document.getElementById('frame') as HTMLImageElement;
const fpsSpan = document.getElementById('fps')!;
const resSpan = document.getElementById('res')!;

img.onload = () => {
  resSpan.textContent = `${img.naturalWidth}x${img.naturalHeight}`;
  fpsSpan.textContent = 'N/A (static)';
};

// Mock WebSocket connection example (replace URL with real server)
function startMockWebSocket() {
  console.log('Mock WebSocket started (no server).');
  // Demonstration only.
}
startMockWebSocket();
