class Solution {
    public List<String> commonChars(String[] words) {

        List<String> list = new ArrayList<>();

        String a[] = words[0].split("");

        for(int i = 0; i < a.length; i++)
        {
            boolean f = true;
            String as = a[i];

            for(int j = 1; j < words.length; j++)
            {
                String an = words[j];

                if(an.contains(as))
                {
                    String tem = an.replaceFirst(as, "#");
                    words[j] = tem;
                }
                else
                {
                    f = false;
                    break;
                }
            }

            if(f)
            {
                list.add(as);
            }
        }

        return list;
    }
}