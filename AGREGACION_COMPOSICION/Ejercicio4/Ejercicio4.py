class Ropa:
    def __init__(self, tipo, material):
        self.tipo = tipo
        self.material = material
    
    def __str__(self):
        return f"Ropa({self.tipo}, {self.material})"


class Ropero:
    def __init__(self, material):
        self.material = material
        self.ropas = []  
        self.nroRopas = 0
    
  
    def adicionar_prendas(self, lista_prendas):
        prendas_agregadas = 0
        
        for prenda in lista_prendas:
            if self.nroRopas < 20:  
                self.ropas.append(prenda)
                self.nroRopas += 1
                prendas_agregadas += 1
                print(f"✓ Prenda adicionada: {prenda}")
            else:
                print(f"✗ Ropero lleno. No se pudo adicionar: {prenda}")
                break
        
        print(f"\nTotal adicionadas: {prendas_agregadas}")
        print(f"Total en ropero: {self.nroRopas}/20")
        return prendas_agregadas
    

    def eliminar_por_criterio(self, material=None, tipo=None):
        if material is None and tipo is None:
            print("Debe especificar al menos un criterio (material o tipo)")
            return 0
        
        prendas_eliminadas = []
        prendas_restantes = []
        
        for prenda in self.ropas:
            if (material and prenda.material == material) or \
               (tipo and prenda.tipo == tipo):
                prendas_eliminadas.append(prenda)
            else:
                prendas_restantes.append(prenda)
        
        self.ropas = prendas_restantes
        self.nroRopas = len(prendas_restantes)
        
        print(f"\n--- Eliminación ---")
        if material:
            print(f"Material: {material}")
        if tipo:
            print(f"Tipo: {tipo}")
        print(f"Prendas eliminadas: {len(prendas_eliminadas)}")
        for prenda in prendas_eliminadas:
            print(f"  • {prenda}")
        
        return len(prendas_eliminadas)

    def mostrar_por_criterio(self, material=None, tipo=None):
        print(f"\n--- Búsqueda ---")
        if material:
            print(f"Material: {material}")
        if tipo:
            print(f"Tipo: {tipo}")
        
        encontradas = []
        
        for prenda in self.ropas:
            cumple = True
            if material and prenda.material != material:
                cumple = False
            if tipo and prenda.tipo != tipo:
                cumple = False
            
            if cumple:
                encontradas.append(prenda)
        
        if encontradas:
            print(f"Prendas encontradas: {len(encontradas)}")
            for prenda in encontradas:
                print(f"  • {prenda}")
        else:
            print("No se encontraron prendas con esos criterios")
        
        return encontradas
    
    def mostrar_todas(self):
        print(f"\n=== ROPERO DE {self.material.upper()} ===")
        print(f"Prendas: {self.nroRopas}/20")
        if self.nroRopas > 0:
            for i, prenda in enumerate(self.ropas, 1):
                print(f"{i}. {prenda}")
        else:
            print("(vacío)")


# ===== EJEMPLO DE USO =====
if __name__ == "__main__":
    # Crear ropero
    mi_ropero = Ropero("madera")
    
    print("=" * 50)
    print("DEMO: SISTEMA DE GESTIÓN DE ROPERO")
    print("=" * 50)
    
    # b) ADICIONAR N PRENDAS
    print("\n>>> ADICIONANDO PRENDAS <<<")
    nuevas_prendas = [
        Ropa("camisa", "algodón"),
        Ropa("pantalón", "jean"),
        Ropa("camisa", "seda"),
        Ropa("chaqueta", "cuero"),
        Ropa("pantalón", "algodón"),
        Ropa("vestido", "seda")
    ]
    mi_ropero.adicionar_prendas(nuevas_prendas)
    mi_ropero.mostrar_todas()
    
    # d) MOSTRAR PRENDAS DE MATERIAL X Y TIPO Y
    print("\n>>> MOSTRAR PRENDAS <<<")
    mi_ropero.mostrar_por_criterio(material="algodón")
    mi_ropero.mostrar_por_criterio(tipo="camisa")
    mi_ropero.mostrar_por_criterio(material="seda", tipo="camisa")
    
    # c) ELIMINAR PRENDAS
    print("\n>>> ELIMINAR PRENDAS <<<")
    mi_ropero.eliminar_por_criterio(material="cuero")
    mi_ropero.mostrar_todas()
    
    mi_ropero.eliminar_por_criterio(tipo="pantalón")
    mi_ropero.mostrar_todas()
