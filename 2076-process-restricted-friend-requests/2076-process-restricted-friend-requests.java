class Solution {
    private int[] parent;
    private int[] rank;

    private int find(int x){
        if(x==parent[x]){
            return x;
        }
        return parent[x]=find(parent[x]);

    }

    private void union(int a, int b){
        int aParent=find(a);
        int bParent=find(b);

        if(aParent == bParent){
            return;
        }
        if(rank[aParent]>rank[bParent]){
            parent[bParent]=aParent;
        }else if(rank[aParent]<rank[bParent]){
            parent[aParent]=bParent;
        }else{
            parent[aParent]=bParent;
            rank[bParent]++;
        }
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        rank=new int[n];
        parent=new int[n];
        boolean[] result=new boolean[requests.length];
        int j=0;

        for(int i=0; i<n; i++){
            parent[i]=i;
        }
        for(int row[] : requests){
            int u=row[0];
            int v=row[1];

            int rootU=find(u);
            int rootV=find(v);

            boolean friends=true;

            if(rootU != rootV){
                for(int[] rows: restrictions){
                    int rootX=find(rows[0]);
                    int rootY=find(rows[1]);

                    if(rootX==rootU && rootY==rootV || rootX==rootV && rootY==rootU){
                        friends=false;
                        break;
                    }
                }
            }
            if(friends){
                union(u,v);
            }
            result[j++]=friends;
        }
        return result;
    }
}