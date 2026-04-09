const devices = [
    { id: 'r1', name: 'R1-Core', type: 'router', x: 400, y: 200, icon: '🌐' },
    { id: 'r2', name: 'R2-Remote', type: 'router', x: 700, y: 200, icon: '🌐' },
    { id: 'sw1', name: 'SW1-LAN_A', type: 'switch', x: 400, y: 400, icon: '🔗' },
    { id: 'sw2', name: 'SW2-LAN_B', type: 'switch', x: 700, y: 400, icon: '🔗' },
    { id: 'pc1', name: 'PC1', type: 'pc', x: 300, y: 550, icon: '💻' },
    { id: 'pc2', name: 'PC2', type: 'pc', x: 400, y: 550, icon: '💻' },
    { id: 'pc3', name: 'PC3', type: 'pc', x: 700, y: 550, icon: '💻' }
];

const connections = [
    ['r1', 'r2'],
    ['r1', 'sw1'],
    ['r2', 'sw2'],
    ['sw1', 'pc1'],
    ['sw1', 'pc2'],
    ['sw2', 'pc3']
];

function renderTopology() {
    const canvas = document.getElementById('topology');
    const connLayer = document.getElementById('connections');
    connLayer.innerHTML = ''; // Clear

    // Create SVG for connections
    const svg = document.createElementNS("http://www.w3.org/2000/svg", "svg");
    svg.setAttribute('width', '100%');
    svg.setAttribute('height', '100%');
    svg.style.position = 'absolute';
    svg.style.top = '0';
    svg.style.left = '0';
    svg.style.pointerEvents = 'none';
    connLayer.appendChild(svg);

    connections.forEach(([id1, id2]) => {
        const d1 = devices.find(d => d.id === id1);
        const d2 = devices.find(d => d.id === id2);
        if (d1 && d2) {
            const line = document.createElementNS("http://www.w3.org/2000/svg", "line");
            line.setAttribute('x1', d1.x + 40);
            line.setAttribute('y1', d1.y + 40);
            line.setAttribute('x2', d2.x + 40);
            line.setAttribute('y2', d2.y + 40);
            line.setAttribute('stroke', '#334155');
            line.setAttribute('stroke-width', '2');
            svg.appendChild(line);
        }
    });

    devices.forEach(device => {
        const el = document.createElement('div');
        el.className = 'device';
        el.style.left = device.x + 'px';
        el.style.top = device.y + 'px';
        el.innerHTML = `
            <div class="icon">${device.icon}</div>
            <div class="label">${device.name}</div>
        `;
        canvas.appendChild(el);
    });
}

document.addEventListener('DOMContentLoaded', () => {
    renderTopology();
});
