package com.nuist.test3NQueen;

import java.util.ArrayList;
import java.util.List;

/**
 * N 皇后问题求解问题
 */
public class Solution {

    /**
     * 求解 N 皇后问题
     *
     * @param n 棋盘大小（n x n）
     * @return 所有合法的皇后放置方案，每个方案由 n 个字符串组成，
     *         'Q' 表示皇后，'.' 表示空位
     */
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> result = new ArrayList<>();
        List<String> ans = new ArrayList<>();
        backtrack(result, ans, n);
        return result;
    }

    /**
     * 回溯搜索所有合法解
     *
     * @param result 用于收集所有合法解的列表
     * @param ans    当前已放置的皇后行（每行一个字符串）
     * @param n      棋盘大小
     */
    private void backtrack(List<List<String>> result, List<String> ans, int n) {
        if (ans.size() == n) {
            result.add(new ArrayList<>(ans));
            return;
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append(".");
        }

        // 尝试在当前行的每一列放置皇后
        for (int col = 0; col < n; col++) {
            sb.setCharAt(col, 'Q');
            if (isOkay(sb.toString(), ans)) {
                ans.add(sb.toString());
                backtrack(result, ans, n);
                ans.remove(ans.size() - 1);
            }
            sb.setCharAt(col, '.');
        }
    }

    /**
     * 判断当前行字符串是否与已放置的皇后冲突
     *
     * @param s   当前行字符串（含一个 'Q'）
     * @param ans 已放置的所有皇后行
     * @return 如果与所有已放置皇后均不冲突返回 true，否则返回 false
     */
    public boolean isOkay(String s, List<String> ans) {
        if (ans.isEmpty()) {
            return true;
        }

        // 检查列冲突
        int col = s.indexOf('Q');
        for (String str : ans) {
            if (str.charAt(col) == 'Q') {
                return false;
            }
        }

        // 检查对角线冲突
        int row = ans.size();
        for (int i = 0; i < ans.size(); i++) {
            String str = ans.get(i);
            int otherCol = str.indexOf('Q');
            int otherRow = i;
            // 主对角线冲突
            if (row - otherRow == col - otherCol) {
                return false;
            }
            // 反对角线冲突
            if (row - otherRow == -(col - otherCol)) {
                return false;
            }
        }

        return true;
    }
}

























