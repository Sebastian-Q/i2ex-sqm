import { useState } from "react";
import ImcController from "./models/imc.controller"

function App() {
  const [formData, setFormData] = useState({ peso: 0, altura: 0}); 
  const [total, setTotal] = useState(0);
  
  const handleChange = (e) => {
    setFormData({ ...formData, [e.target.name]: e.target.value });
  };

  const calcular = async () => {
    const result = await ImcController.calculate({
      peso: formData.peso,
      altura: formData.altura
    });
    setTotal(result);
  }

  return (
    <>
      <nav class="navbar bg-body-tertiary">
        <div class="container-fluid">
          <a class="navbar-brand" href="#">Sebastián Quintero Martínez - 10°C</a>
        </div>
      </nav>

      <div className="container mt-4">
        <h2>Calculadora de IMC</h2>
        <hr />
        <div className="row">
          <div className="col-4">
            <div class="form-floating">
              <input 
                type="number" 
                className="form-control"
                placeholder="Peso"
                name="peso"
                value={formData.peso}
                onChange={handleChange}
              />
              <label for="floatingInput">Peso en Kg</label>
            </div>
          </div>
          <div className="col-4">
            <div class="form-floating">
              <input 
                type="number" 
                className="form-control"
                placeholder="Altura"
                name="altura"
                value={formData.altura}
                onChange={handleChange}
              />
              <label for="floatingInput">Altura en m</label>
            </div>
          </div>
          <div className="col-4">
            <button className="btn btn-primary col-12 h-100" onClick={() => calcular()}>Calcular IMC</button>
          </div>
        </div>
        <br />
        <h3>Resultado de IMC: {total}</h3>
      </div>
    </>
  )
}

export default App
