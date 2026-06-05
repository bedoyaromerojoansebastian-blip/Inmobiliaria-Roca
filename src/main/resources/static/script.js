// 1. Variables globales
let db = JSON.parse(localStorage.getItem("inmuebles")) || [];
let fTipo = "Todos";
let fZona = "Todas";

// 2. Control de Acceso y Carga Inicial
window.onload = () => {
    // Limpiamos rastro de ediciones anteriores para evitar conflictos
    localStorage.removeItem("inmuebleSeleccionado");
    localStorage.removeItem("inmuebleAEditarId"); // Limpiamos también el de edición

    const usuarioLogueado = JSON.parse(localStorage.getItem("usuario"));

    if (usuarioLogueado) {
        const tipo = (usuarioLogueado.tipoUsuario || usuarioLogueado.tipo || usuarioLogueado.rol || "").toString().toUpperCase();
        const linkAgregar = document.getElementById("link-agregar");

        if (tipo.includes("PROPIETARIO") || tipo.includes("INMOBILIARIA")) {
            if (linkAgregar) linkAgregar.style.display = "inline-block";
        }
    } else {
        window.location.href = 'index.html';
    }

    // Aquí podrías hacer un fetch a tu API si ya no quieres usar solo el localStorage
    renderizarTarjetas(db);
};

// 3. Función de Renderizado
function renderizarTarjetas(lista) {
    const contenedor = document.getElementById("contenedor-inmuebles");
    contenedor.innerHTML = "";

    if (lista.length === 0) {
        contenedor.innerHTML = `<p style="grid-column: 1/-1; text-align: center; color: #777; padding: 50px;">No se encontraron inmuebles.</p>`;
        return;
    }

    lista.forEach((inv, index) => {
        const fotos = (inv.imagenes && inv.imagenes.length > 0) ? inv.imagenes : ["Img/Logo.png"];
        let fotoActual = 0;

        const card = document.createElement("div");
        card.className = "card";
        
        // Ajuste clave: Usamos inv.id si existe (del backend) o el index
        const idParaDetalle = inv.idPublicacion || inv.id || index;

        card.innerHTML = `
            <div class="card-img-container">
                <button class="btn-fav" onclick="event.stopPropagation(); toggleFav(this)">
                    <i class="fa-solid fa-heart"></i>
                </button>
                
                ${fotos.length > 1 ? `
                    <button class="arrow arrow-left" id="prev-${index}"><i class="fa-solid fa-chevron-left"></i></button>
                    <button class="arrow arrow-right" id="next-${index}"><i class="fa-solid fa-chevron-right"></i></button>
                ` : ''}
                
                <img src="${fotos[0]}" id="img-card-${index}" class="img-main" onerror="this.src='Img/Logo.png'" style="cursor:pointer">
            </div>
            <div class="card-info" style="padding: 15px;">
                <span class="tag-tipo" style="font-size: 11px; color: #1a4d2e; font-weight: bold; text-transform: uppercase;">
                    ${inv.tipo || 'Inmueble'}
                </span>
                <h3 onclick="verDetalle('${idParaDetalle}')" style="cursor:pointer; margin: 5px 0;">${inv.titulo || 'Sin título'}</h3>
                <p style="color: #666; font-size: 13px;"><i class="fa-solid fa-location-dot"></i> ${inv.ciudad || 'Ubicación'}</p>
                <p style="font-weight: bold; color: #1a4d2e; font-size: 18px; margin-top:10px;">
                    $${Number(inv.precio || 0).toLocaleString('es-CO')}
                </p>
            </div>
        `;

        contenedor.appendChild(card);

        const imgCard = card.querySelector(`#img-card-${index}`);
        imgCard.onclick = () => verDetalle(idParaDetalle);

        if (fotos.length > 1) {
            card.querySelector(`#next-${index}`).onclick = (e) => {
                e.stopPropagation();
                fotoActual = (fotoActual + 1) % fotos.length;
                imgCard.src = fotos[fotoActual];
            };
            card.querySelector(`#prev-${index}`).onclick = (e) => {
                e.stopPropagation();
                fotoActual = (fotoActual - 1 + fotos.length) % fotos.length;
                imgCard.src = fotos[fotoActual];
            };
        }
    });
}

function toggleFav(btn) {
    btn.classList.toggle('active');
}

// CORRECCIÓN AQUÍ: Ahora guarda el ID exacto que espera detalle.html
function verDetalle(id) {
    localStorage.setItem("inmuebleSeleccionadoId", id);
    window.location.href = "detalle.html";
}

function seleccionarTag(btn, cat) {
    const p = btn.parentElement;
    p.querySelectorAll('.tag').forEach(t => t.classList.remove('active'));
    btn.classList.add('active');
    
    if(cat === 'tipo') fTipo = btn.innerText;
    if(cat === 'zona') fZona = btn.innerText;
}

function aplicarFiltros() {
    const ciudad = document.getElementById("filtro-ciudad").value.toLowerCase();
    const precioMax = document.getElementById("filtro-precio").value;

    const filtrados = db.filter(inm => {
        const mTipo = (fTipo === "Todos" || inm.tipo === fTipo);
        const mZona = (fZona === "Todas" || inm.zona === fZona);
        const mCiu = !ciudad || (inm.ciudad && inm.ciudad.toLowerCase().includes(ciudad));
        const mPre = !precioMax || Number(inm.precio) <= Number(precioMax);
        return mTipo && mZona && mCiu && mPre;
    });

    renderizarTarjetas(filtrados);
}