class Solution {
    public List<List<String>> accountsMerge(List<List<String>> accounts) {

        // Email -> Name mapping
        Map<String, String> emailToName = new HashMap<>();

        // Email graph
        Map<String, List<String>> adj = new HashMap<>();

        // Step 1: Build the graph
        for (List<String> account : accounts) {

            String name = account.get(0);

            String firstEmail = account.get(1);

            for (int i = 1; i < account.size(); i++) {

                String email = account.get(i);

                emailToName.put(email, name);

                adj.putIfAbsent(email, new ArrayList<>());

                // Connect every email to the first email
                adj.get(firstEmail).add(email);
                adj.get(email).add(firstEmail);
            }
        }

        // Step 2: DFS traversal
        Set<String> visited = new HashSet<>();

        List<List<String>> result = new ArrayList<>();

        for (String email : adj.keySet()) {

            if (!visited.contains(email)) {

                List<String> mergedEmails = new ArrayList<>();

                dfs(email, adj, visited, mergedEmails);

                // Step 3: Sort emails
                Collections.sort(mergedEmails);

                // Step 4: Add name and emails
                List<String> mergedAccount = new ArrayList<>();

                mergedAccount.add(emailToName.get(email));

                mergedAccount.addAll(mergedEmails);

                result.add(mergedAccount);
            }
        }

        return result;
        
    }

    private static void dfs(String email, Map<String, List<String>> adj, Set<String> visited, List<String> mergedEmails) {
        visited.add(email);
        mergedEmails.add(email);

        for(String neighbour : adj.get(email)) {
            if(!visited.contains(neighbour)) {
                dfs(neighbour, adj, visited, mergedEmails);
            }
        }
    }
}