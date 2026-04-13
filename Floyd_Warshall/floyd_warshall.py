INF = 10**9


def floyd_warshall(graph):
    n = len(graph)
    dist = [row[:] for row in graph]
    nxt = [[None] * n for _ in range(n)]

    for i in range(n):
        for j in range(n):
            if i != j and graph[i][j] < INF:
                nxt[i][j] = j

    print("Floyd-Warshall Trace")
    print("--------------------")

    for k in range(n):
        print(f"Using intermediate vertex {k}")
        for i in range(n):
            for j in range(n):
                if dist[i][k] + dist[k][j] < dist[i][j]:
                    old = dist[i][j]
                    dist[i][j] = dist[i][k] + dist[k][j]
                    nxt[i][j] = nxt[i][k]
                    print(f"  update d[{i}][{j}] : {old} -> {dist[i][j]}")

    return dist, nxt


def build_path(u, v, nxt):
    if nxt[u][v] is None:
        return []

    path = [u]
    while u != v:
        u = nxt[u][v]
        path.append(u)
    return path


def print_distance_matrix(dist):
    print("All-Pairs Shortest Path Matrix")
    for row in dist:
        view = ["INF" if x >= INF else str(x) for x in row]
        print(" ".join(f"{cell:>4}" for cell in view))


if __name__ == "__main__":
    graph = [
        [0, 5, INF, 10],
        [INF, 0, 3, INF],
        [INF, INF, 0, 1],
        [INF, INF, INF, 0],
    ]

    dist, nxt = floyd_warshall(graph)
    print_distance_matrix(dist)

    print("Sample paths")
    for source, target in [(0, 3), (0, 2), (1, 3)]:
        path = build_path(source, target, nxt)
        if path:
            print(f"Path {source} -> {target}: {path}, cost = {dist[source][target]}")
        else:
            print(f"No path from {source} to {target}")
