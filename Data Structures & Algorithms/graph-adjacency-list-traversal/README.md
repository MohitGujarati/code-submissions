# Graph Adjacency List Traversal

🟢 Basic | [View on GeeksforGeeks](https://www.geeksforgeeks.org/problems/print-adjacency-list-1587115620/1)

**Topics:** Graph

---

<p><span style="font-family: arial, helvetica, sans-serif;"><span style="font-size: 18px;">Given an&nbsp;</span></span><span style="font-family: arial, helvetica, sans-serif; font-size: 18px;">undirected graph with&nbsp;</span><strong style="font-family: arial, helvetica, sans-serif; font-size: 18px;">V&nbsp;</strong><span style="font-family: arial, helvetica, sans-serif; font-size: 18px;">nodes represented by 2d array</span><span style="font-family: arial, helvetica, sans-serif;"><span style="font-size: 18px;"> <strong>edges[][]</strong>, create and return an <a href="https://www.geeksforgeeks.org/adjacency-list-meaning-definition-in-dsa/" target="_blank" rel="noopener">adjacency list</a> of the graph</span></span><span style="font-size: 18px; font-family: arial, helvetica, sans-serif;">. 0-based indexing is followed everywhere.</span></p><p><span style="font-size: 18px;"><strong>Example 1:</strong></span></p><pre><span style="font-size: 18px;"><strong>Input: </strong>V = 5, edges = [[0,1], [0,4], [4,1], [4,3], [1,3], [1,2], [3,2]]
<img src="https://media.geeksforgeeks.org/img-practice/prod/addEditProblem/701247/Web/Other/blobid2_1744376584.jpg" width="229" height="186"><br><strong>Output:</strong> [[1, 4], [0, 2, 3, 4], [1, 3], [1, 2, 4], [0, 1, 3]]
<strong>Explanation</strong>:
Node 0 is connected to 1 and 4.<br></span><span style="font-size: 18px;">Node 1 is connected to 0,2,3 and 4.<br></span><span style="font-size: 18px;">Node 2 is connected to 1 and 3.<br>Node 3 is connected to 1,2 and 4.<br>Node 4 is connected to 0,1 and 3.</span>
</pre><pre><span style="font-size: 18px;"><strong>Input: </strong>V = 4, edges = [[0,3], [0,2], [2,1]]
<img src="https://media.geeksforgeeks.org/img-practice/prod/addEditProblem/701247/Web/Other/blobid5_1744376643.jpg" width="223" height="182"> &nbsp;<br><strong>Output:</strong> [[2,3], [2], [0,1], [0]]
<strong>Explanation</strong>:<br></span><span style="font-size: 18px;">Node 0 is connected to 2 and 3.<br>Node 1 is only connected to 2.<br>Node 2 is connected to 0 and 1.<br>Node 3 is only connected to 0.</span></pre>
