# User API

Repo for the User API.

## Cloning
```
git clone --recurse-submodules https://github.com/ds454/user-api.git
```
## Starting the Dev Container

This repo is designed to be used in a devcontainer. To use this repo effectively, docker and the VS Code devcontainer plugin must be installed. To open this repo in a devcontainer...

1) Start VS Code.
2) Open this folder in VS Code.
3) Open the VS Code command palette (`Ctrl + Shift + P` or View:Command Palette).
4) Search for "Reopen in Container" inside the command palette.
5) Hit `Enter`.

## Troubleshooting
- If there is a weird error, do these steps in this order:
    1) Run the apply command from the VS Code bash terminal.
    2) Run "mvn clean compile" from the VS Code bash terminal.
    2) Hit Ctrl+Shift+P to search for commands in the search bar. Run all the following searches from there.
    3) Search Restart and click Java: Restart Java Language Server.
    4) Search Rebuild and click Java: Rebuild Project.
    5) Search Rebuild again and click Rebuild All.
    6) Search Rebuild and click Rebuild Container (Might be included in "Rebuild All." Who can tell?).
- Regenerating the SQL Tables:
    - In the terminal, navigate to local-dev.
    - Start the user database: docker compose up -d user-api-db
    - Drop and recreate the schema: docker compose exec user-api-db psql -U userapi -d userapi -c "DROP SCHEMA public CASCADE; CREATE SCHEMA public;"
    - Have Hibernate recreate the tables: docker compose restart user-api
- Rebuilding the project:
    - Click on the blue box in the lower left to open a menu in the search bar.
    - Click rebuild project.
- Make sure you run the "apply" command whenever you update a protobuf file. This command generates the gRPC files.
- You can view all running containers associated with this project from the cardboard box looking icon on the left. This is the containers plugin.
- You can see everyone's ports in user-api/local-dev/env/common.env.

## Bundled Software
| Software | Version  |
|----------|----------|
| Java     | 25.0.4.1 |
| Maven    | 3.10.0   |
| Docker outside of Docker    | 1.10.1   |
