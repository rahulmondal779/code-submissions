class Solution {
    public String convert(String s, int numRows) {
        List<StringBuilder> stringrows = new ArrayList<>();

        if(numRows == 1 || s.length()<=numRows) {
            return s;
        }

        for(int i = 0; i < numRows; i++) {
            stringrows.add(new StringBuilder());
        }

        Integer presentrow = 0;
        boolean completedRows = false;
        for(char c : s.toCharArray()) {
            stringrows.get(presentrow).append(c);
            if(presentrow == 0 || presentrow == numRows - 1) {
                completedRows = !completedRows;
            }
            int addorRemoveNextRow = completedRows ? 1 : -1;
            presentrow = presentrow + addorRemoveNextRow;
        }

        StringBuilder result = new StringBuilder();
        for(StringBuilder eachRow : stringrows) {
            result.append(eachRow);
        }

        return result.toString();
    }
}