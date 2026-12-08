# API examples

## Start an analysis
`POST /api/analyses`

```json
{"name":"My Java app","sourcePath":"/workspace/my-app/src"}
```

## Inspect results
- `GET /api/analyses`
- `GET /api/analyses/1`
- `GET /api/analyses/1/methods`
- `GET /api/analyses/1/calls`
- `GET /api/analyses/1/unused`

The scan reads `.java` files recursively from a directory on the server running CodeLens. Do not expose this endpoint to untrusted users on a public server.
