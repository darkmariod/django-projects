# Estudio de Go

Inicio: 3 de diciembre de 2026.
Meta: aprender Go desde cero reconstruyendo, paso a paso, una librería real de facturación electrónica del SRI (Ecuador) y usarla en un proyecto de Laravel para Go.

Librería de referencia: [OsirisRoman/sri-ecuador-go](https://github.com/OsirisRoman/sri-ecuador-go) (licencia Apache 2.0). Si se copia código tal cual, se conserva el aviso de licencia y el archivo `NOTICE`.

## Estructura

| Carpeta | Contenido |
|---|---|
| [`00-pruebas/`](00-pruebas/) | Pruebas del entorno (autocompletado con gopls) |
| [`neovim/`](neovim/atajos.md) | Atajos de Neovim y plan de práctica |
| `01-sri/` | Reconstrucción de la librería, una etapa por carpeta (se crea en la etapa 1) |
| `02-laravel-sri/` | Proyecto de Laravel para Go que usa la librería (`laravel new 02-laravel-sri --go`) |

## Ruta de estudio

Cada etapa se construye sobre la anterior. Primero se lee el archivo de la librería original, después se escribe la versión propia a mano y con tests.

| Etapa | Qué se construye | Archivos de referencia | Conceptos de Go |
|---|---|---|---|
| 1 | Clave de acceso de 49 dígitos y dígito verificador módulo 11 | `clave/clave.go` | Módulos, strings, slices, errores con `%w`, tests de tabla |
| 2 | Decimal exacto para dinero | `decimal/decimal.go` | Tipos por valor, `math/big`, por qué no usar `float64` |
| 3 | Tipos comunes y XML | `comprobante/comprobante.go` | Structs, tags `xml:"..."`, `encoding/xml` |
| 4 | Listas genéricas con XML propio | `comprobante/lista.go` | Genéricos, interfaces, `MarshalXML` |
| 5 | Factura mínima con cálculo de totales | `factura/factura.go`, `factura/calculo.go` | Métodos, receptores por puntero |
| 6 | Validación de reglas y de esquema XSD | `comprobante/validacion.go`, `esquema/esquema.go` | Errores como valores, `//go:embed` |
| 7 | Carga del certificado `.p12` | `certificado/certificado.go` | `crypto/x509`, `crypto.Signer` |
| 8 | Canonicalización de XML (C14N) | `internal/xmldom/xmldom.go` | Algoritmos, fuzz tests, paquetes `internal` |
| 9 | Firma XAdES-BES | `xades/xades.go`, `xades/verificar.go` | Criptografía RSA y SHA, base64 |
| 10 | Envío al SRI (recepción y autorización) | `ws/ws.go`, `sri.go`, `sritest/` | `net/http`, `context`, reintentos, servidor falso con `httptest` |
| 11 | Integración en Laravel para Go | Proyecto `02-laravel-sri` | Rutas, handlers y modelos que emiten facturas |

Opcional después de la etapa 11: notas de crédito, retenciones, RIDE en PDF y envío por correo.

## Horario

| Hora | Actividad |
|---|---|
| 08:00 – 08:10 | Práctica de atajos de Neovim |
| 08:10 – 10:00 | Leer el archivo de referencia y escribir la versión propia con tests |
| 15:00 – 16:00 | Lectura del Tour of Go y videos del tema de la etapa |

## Comandos

```bash
go run .            # ejecutar el proyecto de la carpeta actual
go test ./...       # ejecutar todos los tests
go test -race ./... # tests detectando condiciones de carrera
go vet ./...        # revisar errores comunes
```

## Recursos

- [Tour of Go](https://go.dev/tour/) (hay versión en español en la misma página)
- [Learn Go with Tests](https://quii.gitbook.io/learn-go-with-tests)
- [Effective Go](https://go.dev/doc/effective_go)
- Documentación neutral de la librería: carpeta `docs/referencia/` del repositorio original
