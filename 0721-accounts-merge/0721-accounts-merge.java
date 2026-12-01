class Solution {
    public List<List<String>> accountsMerge(List<List<String>> accounts) {

        Map<String, List<String>> graph = new HashMap<>();
        Map<String, String> emailToName = new HashMap<>();

        for (List<String> account : accounts) {
            String name = account.get(0);

            for (int i = 1; i < account.size(); i++) {
                String email = account.get(i);

                graph.putIfAbsent(email, new ArrayList<>());
                emailToName.put(email, name);

                if (i > 1) {
                    String firstEmail = account.get(1);

                    graph.get(firstEmail).add(email);
                    graph.get(email).add(firstEmail);
                }
            }
        }

        Set<String> visited = new HashSet<>();
        List<List<String>> result = new ArrayList<>();

        for (String email : graph.keySet()) {

            if (visited.contains(email)) {
                continue;
            }

            List<String> mergedEmails = new ArrayList<>();
            Stack<String> stack = new Stack<>();

            stack.push(email);
            visited.add(email);

            while (!stack.isEmpty()) {
                String curr = stack.pop();
                mergedEmails.add(curr);

                for (String neighbor : graph.get(curr)) {
                    if (!visited.contains(neighbor)) {
                        visited.add(neighbor);
                        stack.push(neighbor);
                    }
                }
            }

            Collections.sort(mergedEmails);

            List<String> mergedAccount = new ArrayList<>();
            mergedAccount.add(emailToName.get(email));
            mergedAccount.addAll(mergedEmails);

            result.add(mergedAccount);
        }

        return result;
    }
}
