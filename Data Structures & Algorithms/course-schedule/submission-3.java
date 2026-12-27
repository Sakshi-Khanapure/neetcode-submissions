class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adj =new ArrayList<>();
        for(int i=0;i<numCourses;i++)
        {
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<prerequisites.length;i++)
        {
            adj.get(prerequisites[i][1]).add(prerequisites[i][0]);
        }

        int[] inDegree=new int[numCourses];
        for(int i=0;i<numCourses;i++)
        {
            for( int in:adj.get(i))
            {
                inDegree[in]++;
            }
        }

        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<inDegree.length;i++)
        {
            if(inDegree[i]==0)
            {
                q.offer(i);
            }
        }
        int count=0;
        while(!q.isEmpty())
        {
            int num=q.peek();
            q.poll();
            count++;
            for(int in:adj.get(num))
            {
                inDegree[in]--;
                if(inDegree[in]==0)
                {
                    q.offer(in);
                }
            }

        }
        return count==numCourses;

    }
}
