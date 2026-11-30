import java.util.ArrayDeque;
import java.util.Queue;

class Solution {
    private final int[] dr = {-1, 1, 0, 0};
    private final int[] dc = {0, 0, -1, 1};

    public int solution(String[] maps) {
        int[] start = new int[2];
        int[] lever = new int[2];
        int[] exit = new int[2];

        for (int row = 0; row < maps.length; row++) {
            for (int col = 0; col < maps[row].length(); col++) {
                char cell = maps[row].charAt(col);

                if (cell == 'S') {
                    start = new int[]{row, col};
                } else if (cell == 'L') {
                    lever = new int[]{row, col};
                } else if (cell == 'E') {
                    exit = new int[]{row, col};
                }
            }
        }

        int toLever = bfs(maps, start, lever);
        if (toLever == -1) {
            return -1;
        }

        int toExit = bfs(maps, lever, exit);
        if (toExit == -1) {
            return -1;
        }

        return toLever + toExit;
    }

    private int bfs(String[] maps, int[] start, int[] target) {
        int rows = maps.length;
        int cols = maps[0].length();
        boolean[][] visited = new boolean[rows][cols];
        Queue<int[]> queue = new ArrayDeque<>();

        // 큐에 {행, 열, 출발점부터 이동한 횟수}를 저장
        queue.offer(new int[]{start[0], start[1], 0});
        visited[start[0]][start[1]] = true;

        while (!queue.isEmpty()) {
            int[] current = queue.poll();
            int row = current[0];
            int col = current[1];
            int distance = current[2];

            if (row == target[0] && col == target[1]) {
                return distance;
            }

            for (int i = 0; i < 4; i++) {
                int nextRow = row + dr[i];
                int nextCol = col + dc[i];

                if (nextRow < 0 || nextRow >= rows ||
                    nextCol < 0 || nextCol >= cols) {
                    continue;
                }

                if (visited[nextRow][nextCol] ||
                    maps[nextRow].charAt(nextCol) == 'X') {
                    continue;
                }

                visited[nextRow][nextCol] = true;
                queue.offer(new int[]{nextRow, nextCol, distance + 1});
            }
        }

        return -1;
    }
}