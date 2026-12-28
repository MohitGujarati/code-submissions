# Distance of Nearest 1 in Grid

🟢 Basic | [View on GeeksforGeeks](https://www.geeksforgeeks.org/problems/distance-of-nearest-cell-having-1-1587115620/1)

**Topics:** Matrix, Graph, BFS

---

<p><span style="font-size: 14pt;">Given a binary <strong>grid[][],</strong>&nbsp;where each cell contains either 0 or 1, find the distance of the nearest <strong>1</strong>&nbsp;for every cell in the grid.<br>The distance between two cells (i<sub>1</sub>, j<sub>1</sub>)&nbsp; and (i<sub>2</sub>, j<sub>2</sub>) is calculated as <strong>|i<sub>1</sub> - i<sub>2</sub>| + |j<sub>1</sub> - j<sub>2</sub>|<sub>.</sub></strong>&nbsp;<br></span><span style="font-size: 14pt;">You need to return a matrix of the same size, where each cell (i, j) contains the minimum distance from grid[i][j] to the nearest cell having value 1.</span></p><p><strong><span style="font-size: 14pt;">Note:&nbsp;</span></strong><span style="font-size: 14pt;">It is guaranteed that there is at least one cell with value 1 in the grid.</span></p><p><span style="font-size: 14pt;"><strong>Examples</strong></span></p><pre><span style="font-size: 14pt;"><strong>Input: </strong>grid[][] = [[0, 1, 1, 0], [1, 1, 0, 0], [0, 0, 1, 1]]
<strong>Output: </strong>[[1, 0, 0, 1], [0, 0, 1, 1], [1, 1, 0, 0]]
<strong>Explanation: </strong>The grid is -<br><img src="https://media.geeksforgeeks.org/img-practice/prod/addEditProblem/913655/Web/Other/blobid0_1761546366.webp" width="239" height="211">
- 0's at (0,0), (0,3), (1,2), (1,3), (2,0) and (2,1) are at a distance of 1 from 1's at (0,1), (0,2), (0,2), (2,3), (1,0) and (1,1) respectively.
<img src="https://media.geeksforgeeks.org/img-practice/prod/addEditProblem/701275/Web/Other/blobid0_1745302650.jpg" width="232" height="205"></span></pre><pre><span style="font-size: 14pt;"><strong>Input: </strong>grid[][] = [[1, 0, 1], [1, 1, 0], [1, 0, 0]]
<strong>Output: </strong>[[0, 1, 0], [0, 0, 1], [0, 1, 2]]
<strong>Explanation: </strong>The grid is -<br><img src="https://media.geeksforgeeks.org/img-practice/prod/addEditProblem/913655/Web/Other/blobid1_1761546409.webp" width="251" height="222">
- 0's at (0,1), (1,2), (2,1) and (2,2) are at a  distance of 1, 1, 1 and 2 from 1's at (0,0), (0,2), (2,0) and (1,1) respectively.
<img src="https://media.geeksforgeeks.org/img-practice/prod/addEditProblem/701275/Web/Other/blobid1_1745302675.jpg" width="249" height="219"></span></pre>
