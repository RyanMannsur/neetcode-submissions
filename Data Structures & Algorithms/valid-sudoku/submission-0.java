class Solution {
    public boolean isValidSudoku(char[][] board) {
        Map<Integer, Set<Integer>> rowsMap = new HashMap<>();
        Map<Integer, Set<Integer>> columnsMap = new HashMap<>();
        Map<Integer, Set<Integer>> miniBoardMap = new HashMap<>();
        

        for(int i = 0; i < board.length; i++) {
            for(int j = 0; j < board[i].length; j++) {

                char current_value_char = board[i][j];

                if (current_value_char == '.') continue;

                int current_value = Character.getNumericValue(current_value_char);
                
                rowsMap.putIfAbsent(i, new HashSet<>());
                Set<Integer> rowValue = rowsMap.get(i);
                if (rowValue.contains(current_value)) return false;
                rowValue.add(current_value);

                columnsMap.putIfAbsent(j, new HashSet<>());
                Set<Integer> columnValue = columnsMap.get(j);
                if (columnValue.contains(current_value))  return false;
                columnValue.add(current_value);

                int key = 0;
                if (i<3) {
                    if (j<3) key = 0;
                    if (j>=3 && j<6) key = 1;
                    if (j>=6) key = 2;
                }

                if (i>=3 && i<6) {
                    if (j<3) key = 3;
                    if (j>=3 && j<6) key = 4;
                    if (j>=6) key = 5;
                }

                if (i>=6) {
                    if (j<3) key = 6;
                    if (j>=3 && j<6) key = 7;
                    if (j>=6) key = 8;
                }

                miniBoardMap.putIfAbsent(key, new HashSet<>());
                Set<Integer> miniBoardValue = miniBoardMap.get(key);
                if (miniBoardValue.contains(current_value)) return false;
                miniBoardValue.add(current_value);
            }
        }

        return true;
    }
}