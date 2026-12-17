# Contributing to Truveno

Thank you for your interest in Truveno! This guide explains how to propose changes and what to expect from the review.

Truveno is in early development. The backend is being built first, and many product and technical decisions are still open. That makes discussion as valuable as code right now.

## Ways to contribute

- **Report a bug** by opening an issue with steps to reproduce it.
- **Suggest an idea** by opening an issue that describes the problem it solves.
- **Join a discussion** on open issues, especially those about decisions still being made.
- **Improve the documentation**, including fixing typos and clarifying explanations.
- **Write code** for an existing issue (see below).

## Before writing code

**Open or comment on an issue first** for anything beyond a small fix. Describe what you want to change and how. This avoids spending time on a pull request that conflicts with the project's direction or with work already in progress.

Issues labeled `good first issue` are small, well-defined tasks for new contributors.

## Product principles

Pull requests must respect these decisions. A change that goes against them will not be merged, even if the code is good.

- **No public user search.** People cannot be found by name, username or email.
- **Discovery only by Truveno number.** Personal connections start from a known Truveno number.
- **Mutual connections.** Personal profiles do not have followers; both people must accept.
- **Pages are the public space.** Following and public discovery exist only for pages.
- **Data minimization.** Collect and store only what is genuinely needed.

## Contributor License Agreement

Before your first pull request can be merged, you need to sign the [Contributor License Agreement](CLA.md). A bot comments on your pull request with a link; signing takes one click and covers all your future contributions.

You keep the copyright of your work. The CLA grants the project a license to use it and includes a commitment that every contribution will always be distributed as open source as well. See [CLA.md](CLA.md) for the full text.

## Development setup

### Prerequisites

- Java 17
- Docker (for the database, once it is added to the project)
- Maven is optional: the project includes the Maven Wrapper

### Build and test

```bash
./mvnw test
```

All tests must pass before a pull request is reviewed.

## Architecture guidelines

Truveno is a **modular monolith**: one application, divided into modules by domain (for example, accounts, connections and messaging).

- Each module exposes only what other modules need, through public services, DTOs and events in its root package. Entities and repositories stay internal.
- Modules refer to each other by ID (`UUID`), never by entity.
- A module never uses another module's repository.
- Database changes are made through new Flyway migrations. Never edit a migration that has already been merged.

If you are unsure where something belongs, ask in the issue before writing the code.

## Pull request workflow

1. **Fork** the repository and create a branch from `main` in your fork:
   ```bash
   git switch -c feat/short-description
   ```
2. **Make your changes**, with tests for new behavior.
3. **Run the tests** with `./mvnw test`.
4. **Push** the branch to your fork and **open a pull request** to `Truveno/backend:main`.
5. **Fill in the description**: what changed, why, and how you tested it. Link the related issue (for example, `Closes #12`).
6. **Sign the CLA** if the bot asks you to.

Keep pull requests focused on one change. Several small pull requests are reviewed faster than one large pull request.

## Commit messages

Use [Conventional Commits](https://www.conventionalcommits.org/):

```text
<type>(<scope>): <short description>
```

| Type | Use for |
|---|---|
| `feat` | A new feature |
| `fix` | A bug fix |
| `docs` | Documentation only |
| `test` | Adding or changing tests |
| `refactor` | Code changes that neither fix a bug nor add a feature |
| `chore` | Build, dependencies and tooling |

Examples:

```text
feat(connections): add connection request endpoint
fix(users): reject usernames with uppercase letters
```

Write commit messages in English.

## Review process

- A maintainer reviews every pull request. Reviews focus on fit with the product, design, security and tests.
- You may be asked for changes. This is a normal part of the process, not a rejection.
- Pull requests are merged with **squash and merge**, so your branch becomes a single commit on `main`. The pull request title is used as the commit message, so it should follow the commit convention above.
- Truveno is maintained in free time, so reviews may take a few days.

## Reporting security issues

**Do not open a public issue for security vulnerabilities.** Report them privately through GitHub: on the repository page, go to **Security** and click **Report a vulnerability**. Please include steps to reproduce the problem.

## License

By contributing, you agree that your contributions are licensed under the [GNU Affero General Public License v3.0](LICENSE), under the terms of the [Contributor License Agreement](CLA.md).
