package org.example;

import java.math.BigInteger;
import java.time.LocalTime;
import java.util.*;
import java.util.stream.Collectors;

public class TransactionMainClass {

    public static void main(String[] args) {
        //System.out.println(invalidTransactions(new String[]{"alice,20,800,mtv","alice,50,1200,mtv"}));

        //System.out.println(halveArray(new int[]{5, 19, 8, 1}));

        //s = "aababcaab", maxLetters = 2, minSize = 3, maxSize = 4
        //System.out.println(maxFreq("abcde", 2, 3, 3));

        //System.out.println(maxAlternatingSum(new int[]{1,2,3}));

        //System.out.println(maxPairStrength(new int[]{4,6,8}));

        //System.out.println(nearestDrone(new int[][]{{0,0,8},{2,2,9}}, new int[]{3,4}));

        //System.out.println(uniformArray(new int[]{}));

        //System.out.println(countCommas(1004590));

        //System.out.println(countRatioSubarrays(new int[]{304,979,652,115}, 182, 922));

        //System.out.println(countRotations("aa", 1));

        //System.out.println(minimumLength("abaacbcbb"));

        //Input: series1 = [[1,3],[4,1]], series2 = [[2,2],[5,2]]
        //System.out.println(aggregateTimeSeries(new int[][]{{1, 3}, {4, 1}}, new int[][]{{2, 2}, {5, 2}}));

        //System.out.println(removeAlmostEqualCharacters("aacb"));
        //System.out.println(countValidSubarrays(new int[]{1,100,1}, 1));

        int t = 102;

        //System.out.println(Math.ceilMod(102, 10));
        //System.out.println(Math.floorMod(102, 10));

        //System.out.println(decodeCiphertext("iveo    eed   l te   olc", 4));

        //System.out.println(minSwaps(new int[]{0, 1, 0, 1, 1, 0, 0}));

        //System.out.println(clearStars1("d*yke*"));

        //System.out.println(maximumGain("cdbcbbaaabab", 4, 5));

        //System.out.println(maxConsecutive(2, 9, new int[]{4, 6}));

        //System.out.println(numSubarraysWithSum(new int[]{1, 0, 1, 0, 1}, 2));

        //System.out.println(longestBalanced("abbac"));

        //System.out.println(queryString("110101011011000011011111000000", 15));

        //System.out.println(findMirrorException(new int[]{19, 18, 18, 18, 91}));

        //System.out.println(Arrays.toString(simulateArray(new int[]{3, 1, 2, 4, 2}, 1)));

        //System.out.println(maximumLength("aaaa"));

        //System.out.println(numberOfSubstrings("00011"));
        System.out.println(lengthOfLIS(new int[]{10,9,2,5,3,7,101,18}));

    }

    public int longestGoodSubsequence(int[] nums) {
        int len = nums.length;

        if(len % 2 != 0) return (len/2) + 1;

        return len/2;

    }

    public static int lengthOfLIS(int[] nums) {

        int len = nums.length;

        int maxCount = 0;

        for(int i = 0; i < len; i++){
            int count = 0;
            int max = nums[i];
            for(int j = i+1; j < len; j++) {
                if(max < nums[j]) {
                    count++;
                    max = nums[j];
                }
            }

            maxCount = Math.max(maxCount, count);
        }

        return maxCount;
    }

    /*You are given a binary string s.
Return the number of substrings with dominant ones.
A string has dominant ones if the number of ones in the string is greater than or equal to the square of the number of zeros in the string.
*/
    public static int numberOfSubstrings(String s) {

        int len = s.length();
        int count = 0;

        for(int i = 0; i < len; i++) {
            int oneCount = 0;
            int zeroCount = 0;
            for (int j = i; j < len; j++) {
                if(s.charAt(j) == '0') zeroCount++;
                else oneCount++;

                if(oneCount >= (zeroCount * zeroCount)) count++;

            }
        }

        return count;
    }

    public static int maximumLength(String s) {

        Map<String, Integer> map = new HashMap<>();
        int len = s.length();

        for(int i = 0; i < len; i++) {
            StringBuilder stringBuilder = new StringBuilder();
            for(int j = i; j < len; j++) {
                stringBuilder.append(s.charAt(j));
                map.put(stringBuilder.toString(), map.getOrDefault(stringBuilder.toString(), 0) +1);
            }
        }

        return map.entrySet()
                .stream()
                .filter(x -> x.getValue() >= 3 && Arrays.stream(x.getKey().split("")).collect(Collectors.toSet()).size() == 1)
                .map(x -> x.getKey().length()).min(Comparator.reverseOrder())
                .orElse(-1);


    }

    public static int[] simulateArray(int[] nums, int k) {

        int[] copy = Arrays.copyOf(nums, nums.length);

        for (int i = 0; i < k; i++) {
            int len = copy.length;

            for (int i1 = 0; i1 < len; i1++) {
                if (i1 > 0 && nums[i1] > nums[i1 - 1]) {
                    copy[i1] = copy[i1] + 1;
                }
                if (i1 < len - 1 && nums[i1] <= nums[i1 + 1]) {
                    copy[i1] = copy[i1] - 1;

                }
            }

            nums = Arrays.copyOf(copy, len);


        }

        return nums;

    }

    public static int findMirrorException(int[] nums) {

        Set<Integer> set = Arrays.stream(nums)
                .boxed()
                .collect(Collectors.toSet());

        for (int i : nums) {
            String s = new StringBuilder(i + "").reverse().toString();
            if (s.charAt(0) == '0') {
                StringBuilder sb = new StringBuilder();
                boolean flag = true;
                for (char c : s.toCharArray()) {
                    if (flag & c == '0') {
                        continue;
                    } else if (flag && c != '0') {
                        flag = false;
                        sb.append(c);
                    } else {
                        sb.append(c);
                    }
                }
                if (!set.contains(Integer.parseInt(sb.toString()))) return i;

            } else {
                if (!set.contains(Integer.parseInt(s))) return i;
            }

        }

        return -1;

    }

    public static int longestBalanced(int[] nums) {

        int len = nums.length;
        int max = 0;

        for (int i = 0; i < len; i++) {
            int even = 0;
            int odd = 0;
            int count = 0;
            Set<Integer> set = new HashSet<>();
            for (int j = i; j < len; j++) {
                if (nums[j] % 2 == 0) {
                    if (set.add(nums[j])) {
                        even++;
                    }
                } else {
                    if (set.add(nums[j])) {
                        odd++;
                    }
                }
                count++;

                if (even == odd) max = Math.max(max, count);

            }
        }

        return max;
    }


    public static boolean queryString1(String s, int n) {
        for (int i = 1; i <= n; i++) {
            if (!s.contains(Integer.toBinaryString(i))) return false;
        }

        return true;
    }

    public static boolean queryString(String s, int n) {

        int len = s.length();


        int[] arr = new int[n + 1];
        arr[0] = 1;
        for (int i = 0; i < len; i++) {
            StringBuilder stringBuilder = new StringBuilder();
            for (int j = i; j < len; j++) {

                stringBuilder.append(s.charAt(j));
                if (stringBuilder.length() > 30) break;
                int i1 = Integer.parseInt(stringBuilder.toString(), 2);
                if (i1 <= n) {
                    arr[i1] = 1;
                }

            }
        }

        for (int i = 0; i < n + 1; i++) {
            if (arr[i] == 0) return false;
        }

        return true;
    }

    public static int longestBalanced(String s) {

        int len = s.length();

        List<String> list = new ArrayList<>();

        int maxCount = 0;

        for (int i = 0; i < len; i++) {
            StringBuilder stringBuilder = new StringBuilder();
            Map<Character, Integer> map = new HashMap<>();
            for (int j = i; j < len; j++) {
                char t = s.charAt(j);
                map.put(t, map.getOrDefault(t, 0) + 1);
                stringBuilder.append(t);
                if (new HashSet<>(map.values()).size() == 1) maxCount = Math.max(maxCount, stringBuilder.length());
            }
        }

        return maxCount;

    }

    public String repeatLimitedString1(String s, int repeatLimit) {

        Map<String, Long> map = Arrays.stream(s.split(""))
                .collect(Collectors.groupingBy(k -> k, Collectors.counting()))
                .entrySet()
                .stream().sorted(Map.Entry.<String, Long>comparingByKey().reversed())
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (e1, e2) -> e1,
                        LinkedHashMap::new));


        return "";


    }

    public static int countDominantElements(int[] nums) {
        int len = nums.length;

        int count = 0;

        for (int i = 0; i < len; i++) {
            if (i == 0) {
                if (len == 1) {
                    count++;
                } else if (nums[0] >= nums[i + 1]) count++;

            } else if (i == len - 1) {
                if (nums[i] >= nums[i - 1]) count++;

            } else if ((double) nums[i] >= ((nums[i - 1] + nums[i + 1]) / (double) 2)) count++;
        }

        return count;
    }


    public static String[] assignUmbrella(int[] rain) {

        int countAlice = 0;
        int countBob = 0;

        int len = rain.length;
        String ALICE = "Alice";
        String BOB = "Bob";
        String NONE = "None";
        String[] ans = new String[len];

        for (int i = 0; i < len; i++) {

            if (rain[i] == 1) {
                if (i + 1 < len) {
                    if (rain[i + 1] == 1) {
                        if (countAlice == countBob) {
                            ans[i] = ALICE;
                            countAlice++;
                        } else if (countAlice < countBob) {
                            ans[i] = ALICE;
                            countAlice++;

                        } else {
                            ans[i] = BOB;
                            countBob++;
                        }
                    } else {
                        ans[i] = BOB;
                        countBob++;
                    }
                } else {
                    countBob++;
                    ans[i] = BOB;
                }
            } else {
                ans[i] = NONE;
            }
        }

        return ans;

    }


    public static int countMatchingSubarrays(int[] nums, int[] pattern) {


        int len = nums.length;
        int patternLen = pattern.length;
        int count = 0;

        for (int i = 0; i < len; i++) {
            if (i + patternLen + 1 <= len) {
                int[] temp = Arrays.copyOfRange(nums, i, i + patternLen + 1);
                int tempLen = temp.length;
                boolean flag = true;
                int currPatIndex = 0;
                for (int ii = 1; ii < tempLen; ii++) {
                    if (pattern[currPatIndex] == 1 && temp[ii] <= temp[ii - 1]) {
                        flag = false;
                        break;
                    }

                    if (pattern[currPatIndex] == 0 && temp[ii] != temp[ii - 1]) {
                        flag = false;
                        break;
                    }

                    if (pattern[currPatIndex] == -1 && temp[ii] >= temp[ii - 1]) {
                        flag = false;
                        break;
                    }

                    currPatIndex++;
                }

                if (flag) count++;
            }

        }

        return count;
    }


    public static int numSubarraysWithSum(int[] nums, int goal) {

        int len = nums.length;
        int count = 0;
        for (int i = 0; i < len; i++) {
            int sum = 0;
            for (int j = i; j < len; j++) {
                sum += nums[j];
                if (sum == goal) count++;

                if (sum > goal) break;
            }
        }

        return count;
    }

    public boolean canRemoveAll(int[] types, int[] colors, int[] groupSize) {

        boolean flag = true;
        for (int group : groupSize) {
            int temp = group;
            int type = types[0];
            int count = 1;
            for (int i = 1; i < types.length; i++) {
                if (temp == count) {

                }
            }
        }

        return flag;
    }

    public boolean canTransform(int[] source, int[] target) {

        return Arrays.stream(source).asLongStream().sum()
                == Arrays.stream(target).asLongStream().sum();
    }

    public List<List<String>> findMismatchedSegments(String s1, String s2) {

        List<List<String>> ans = new ArrayList<>();

        int len = s1.length();
        StringBuilder temp1 = new StringBuilder();
        StringBuilder temp2 = new StringBuilder();
        for (int i = 0; i < len; i++) {
            if (s1.charAt(i) != s2.charAt(i)) {
                temp1.append(s1.charAt(i));
                temp2.append(s2.charAt(i));
            } else {
                if (temp1.isEmpty()) {
                    continue;
                } else {
                    ans.add(List.of(temp1.toString(), temp2.toString()));
                    temp1 = new StringBuilder();
                    temp2 = new StringBuilder();
                }
            }

        }

        if (!temp1.isEmpty()) {
            ans.add(List.of(temp1.toString(), temp2.toString()));
        }

        return ans;

    }

    public int countConsistent(int[] nums) {

        int count = 0;
        int len = nums.length;

        for (int i = 0; i < len; i++) {
            int smallest = nums[i];
            int temp = 1;
            int bitWise = nums[i];
            for (int j = i; j < len; j++) {

                if (temp == 1) {
                    count++;
                    temp++;
                } else {
                    smallest = Math.min(nums[j], smallest);
                    bitWise = bitWise & nums[j];

                    if (bitWise == smallest) count++;
                }
            }
        }

        return count;
    }


    public int[] closestDivisors(int num) {

        List<Integer> num1 = getAllDivisorsNaive(num + 1);

        List<Integer> num2 = getAllDivisorsNaive(num + 2);

        return num1.stream().reduce(Integer::sum).get() > num2.stream().reduce(Integer::sum).get() ? num1.stream().mapToInt(aaa -> aaa).toArray() :
                num2.stream().mapToInt(aaa -> aaa).toArray();

    }

    public static List<Integer> getAllDivisorsNaive(int n) {
        List<Integer> divisors = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                divisors.add(i);
            }
        }

        return divisors;
    }

    public static int maxConsecutive1(int bottom, int top, int[] special) {

        Arrays.sort(special);
        int len = special.length;
        for (int i = 0; i < len; i++) {

            //if(bottom < i && top < )

        }
        return 0;
    }

    public static int maxConsecutive(int bottom, int top, int[] special) {

        Set<Integer> set = Arrays.stream(special)
                .boxed()
                .collect(Collectors.toSet());
        int start = bottom;
        int end = top;

        int max = 0;
        List<List<Integer>> ans = new ArrayList<>();
        boolean flag = false;
        for (int i = bottom; i <= top; i++) {
            if (i == 616) {
                System.out.println("test");
            }
            if (flag) {
                start = i;
                end = i;
                flag = false;
                if (set.contains(i)) {
                    flag = true;
                }
            } else {

                if (set.contains(i)) {
                    if (!set.contains(start)) {
                        ans.add(List.of(start, end));
                        max = Math.max(max, (end - start) + 1);
                        flag = true;
                    } else {
                        flag = true;
                    }
                } else {
                    end = i;
                }
            }
        }

        if (!set.contains(start)) {
            int len = ans.size();
            if (len != 0) {
                List<Integer> temp = ans.get(len - 1);
                if (temp.get(0) != start && temp.get(1) != end) {
                    ans.add(List.of(start, end));
                    max = Math.max(max, (end - start) + 1);
                }
            } else {

                ans.add(List.of(start, end));
                max = Math.max(max, (end - start) + 1);
            }
        }

        return max;

        /*System.out.println(ans);

        return ans.isEmpty() ? 0 : ans
                .stream().map(x -> (x.getLast() - x.getFirst()) + 1).sorted(Comparator.reverseOrder()).findFirst().get();*/


    }

    public static List<List<Integer>> findDisappearedNumbers(int[] nums, int lower, int upper) {

        Set<Integer> set = Arrays.stream(nums)
                .boxed()
                .collect(Collectors.toSet());
        int start = lower;
        int end = lower;

        List<List<Integer>> ans = new ArrayList<>();
        boolean flag = false;
        for (int i = lower; i <= upper; i++) {
            if (i == 616) {
                System.out.println("test");
            }
            if (flag) {
                start = i;
                end = i;
                flag = false;
                if (set.contains(i)) {
                    flag = true;
                }
            } else {

                if (set.contains(i)) {
                    if (!set.contains(start)) {
                        ans.add(List.of(start, end));
                        flag = true;
                    } else {
                        flag = true;
                    }
                } else {
                    end = i;
                }
            }
        }

        if (!set.contains(start)) {
            int len = ans.size();
            if (len != 0) {
                List<Integer> temp = ans.get(len - 1);
                if (temp.get(0) != start && temp.get(1) != end) {
                    ans.add(List.of(start, end));
                }
            } else {

                ans.add(List.of(start, end));
            }
        }


        return ans;

    }


    public int minMergedInteger(int[] nums) {

        int smallest = Integer.MAX_VALUE;

        for (int i = 0; i < nums.length; i += 2) {
            smallest = Math.min(smallest, Integer.parseInt(nums[i] + "" + nums[i + 1]));
        }

        return smallest;
    }

    public static int maximumGain(String s, int x, int y) {

        /*Remove substring "ab" and gain x points.
For example, when removing "ab" from "cabxbae" it becomes "cxbae".
Remove substring "ba" and gain y points.
For example, when removing "ba" from "cabxbae" it becomes "cabxe".*/

        Stack<Character> stack = new Stack<>();

        int sum = 0;

        for (char c : s.toCharArray()) {
            if (stack.isEmpty()) {
                stack.push(c);
            } else {
                if (c == 'b') {
                    if (stack.peek() == 'a') {
                        sum += x;
                        stack.pop();
                    } else stack.push(c);
                } else if (c == 'a') {
                    if (stack.peek() == 'b') {
                        sum += y;
                        stack.pop();
                    } else stack.push(c);
                } else {
                    stack.push(c);
                }
            }
        }

        return sum;


    }

    public static String clearStars1(String s) {

        int smallestIndex = 0;
        char smallest = s.charAt(0);

        int currStar = -1;

        String tempS = s;

        while (tempS.contains("*")) {

            boolean starFlag = false;
            smallestIndex = 0;
            smallest = tempS.charAt(0);

            for (int i = 1; i < tempS.length(); i++) {
                if (tempS.charAt(i) != '*') {
                    if (tempS.charAt(i) < smallest) {
                        smallestIndex = i;
                        smallest = tempS.charAt(i);
                    } else if (tempS.charAt(i) == smallest) {
                        smallestIndex = i;
                    }
                } else {
                    starFlag = true;
                    currStar = i;
                    break;
                }
            }

            if (starFlag) {
                tempS = tempS.substring(0, smallestIndex) + tempS.substring(smallestIndex + 1);
                tempS = tempS.replaceFirst("\\*", "");
            } else {
                break;
            }

        }

        return tempS;

    }

    public String clearStars(String s) {


        Stack<Character> stack = new Stack<>();
        char[] arr = s.toCharArray();

        for (char a : arr) {
            if (a != '*') {
                stack.push(a);
            } else {
                stack.pop();
            }
        }

        StringBuilder temp = new StringBuilder();
        for (char a : stack) temp.insert(0, a);

        return temp.toString();
    }


    public int calculateScore(int a, int b) {


        int s1 = Integer.toBinaryString(a).replace("0", "").length();
        int s2 = Integer.toBinaryString(b).replace("0", "").length();

        return s1 >= s2 ? (s1 * s2) : (s2 / s1);
    }

    public double minPrice(int[] prices, int[] discounts) {

        Arrays.sort(prices);
        Arrays.sort(discounts);

        int priceInd = prices.length - 1;
        int discountInd = discounts.length - 1;
        double sum = 0;
        while (priceInd >= 0) {
            if (discountInd >= 0) {
                sum += (prices[priceInd] * (100 - discounts[discountInd])) / 100D;
                priceInd--;
                discountInd--;
            } else {
                sum += prices[priceInd];
                priceInd--;
            }
        }

        return sum;
    }


    public int peakValleyDifference(int[] nums) {

        int len = nums.length;


        int sumPeak = 0;
        int sumVally = 0;

        for (int i = 1; i < len - 1; i++) {
            if (nums[i] > nums[i - 1] && nums[i] > nums[i + 1]) sumPeak += nums[i];
            else if (nums[i] < nums[i - 1] && nums[i] < nums[i + 1]) sumVally += nums[i];
        }

        return sumPeak - sumVally;

    }


    public int minCost(int n) {

        int count = 0;
        for (int i = 1; i < n; i++) {
            count += i;
        }

        return count;
    }


    public int minMoves2(int[] nums) {

        Arrays.sort(nums);

        int len = nums.length;

        int i = 0;
        int j = len - 1;
        int count = 0;
        while (i < j) {
            count += nums[j] - nums[i];
            j--;
            i++;
        }

        return count;
    }

    public static int minSwaps(int[] nums) {

        int countR = 0;
        for (int i : nums) {
            if (i == 1) countR++;
        }
        int countL = countR;

        int totalSwapL = 0;
        int len = nums.length;

        for (int i = 0; i < len; i++) {
            if (countL > 0) {
                if (nums[i] == 0) totalSwapL++;
                countL--;
            } else break;
        }

        int totalSwapR = 0;

        for (int i = len - 1; i >= 0; i--) {
            if (countR > 0) {
                if (nums[i] == 0) totalSwapR++;
                countR--;
            } else break;
        }

        return Math.min(totalSwapL, totalSwapR);

    }

    public int minDeletions(int[] nums) {

        Stack<Integer> stack = new Stack<>();
        int count = 0;
        for (int i : nums) {
            if (stack.isEmpty()) {
                stack.push(i);
            } else {
                if (stack.peek() == i) {
                    count++;
                } else {
                    stack.push(i);
                }
            }
        }

        return count;
    }


    public static boolean isPossibleToRearrange(String s, String t, int k) {

        int len = s.length();
        int t1 = len / k;
        Map<String, Integer> map = new HashMap<>();

        for (int i = 0; i < len; i = i + t1) {
            String temp = s.substring(i, i + t1);
            map.put(temp, map.getOrDefault(temp, 0) + 1);
        }


        boolean flag = true;

        for (int i = 0; i < len; i = i + t1) {
            String temp = t.substring(i, i + t1);

            if (map.containsKey(temp) && map.get(temp) > 0) {
                map.put(temp, map.get(temp) - 1);
            } else {
                flag = false;
                break;
            }

        }

        return flag;
    }


    public boolean searchMatrix(int[][] matrix, int target) {

        int row = matrix.length;
        int col = matrix[0].length;

        for (int i = 0; i < row; i++) {
            if (target >= matrix[i][0] && target <= matrix[i][col - 1]) {
                int tempCol = 0;
                while (tempCol < col) {
                    if (matrix[i][tempCol] > target) break;
                    if (matrix[i][tempCol] == target) return true;
                    tempCol++;
                }

            }
        }

        return false;

    }

    public static String decodeCiphertext(String encodedText, int rows) {
        //iveo    eed   l te   olc row = 4

        String[] srr = encodedText.split("");

        int col = encodedText.length() / rows;

        int currRow = 0;
        int currCol = 0;
        String[][] arr = new String[rows][col];

        for (String s : srr) {
            if (currCol < col) {
                arr[currRow][currCol] = s;
                currCol++;
            } else {
                currRow += 1;
                currCol = 0;
                arr[currRow][currCol] = s;
                currCol++;
            }
        }

        System.out.println(Arrays.toString(srr));

        int tempC = 0;
        int curR = 0;
        int curC = 0;

        StringBuilder stringBuilder = new StringBuilder();

        while (tempC < col) {
            if (curR < rows && curC < col) {
                stringBuilder.append(arr[curR][curC]);
                curR++;
                curC++;
            } else {
                tempC += 1;
                curC = tempC;
                curR = 0;
            }
        }


        System.out.println(stringBuilder.toString());

        return stringBuilder.toString().stripTrailing();


    }

    public static int countValidSubarrays(int[] nums, int x) {

        int len = nums.length;
        int count = 0;
        for (int i = 0; i < len; i++) {
            long sum = 0;
            for (int j = i; j < len; j++) {
                sum += nums[j];
                int last = Math.floorMod(sum, 10);

                if (last == x) {
                    long temp = sum;
                    while (temp >= 10) temp /= 10;
                    if (temp == x) count++;
                }
            }
        }
        return count;

    }

    public static int removeAlmostEqualCharactersV2(String word) {

        int len = word.length();
        int count = 0;
        char[] chars = word.toCharArray();
        for (int i = 0; i < len; i += 2) {
            if (i + 1 < len) {
                if (chars[i] == chars[i + 1]) {
                    count++;
                } else if (chars[i] + 1 == chars[i + 1]) {
                    count++;
                } else if (chars[i] == chars[i + 1] + 1) {
                    count++;
                }
            }
        }

        return count;

        //if(count == 2) return 2;

        //return count % 2 == 0 ? count/2 : (count/2 +1);

    }

    public int minQueenMoves(int[] source, int[] target) {

        if (source[0] == target[0] && source[1] == target[1]) return 0;
        else if (source[0] == target[0] || source[1] == target[1]) return 1;
        else if (Math.abs(source[0] - target[0]) == Math.abs(source[1] - target[1])) return 1;
        else return 2;
    }

    public static int removeAlmostEqualCharacters(String word) {

        int len = word.length();
        int count = 0;
        char[] chars = word.toCharArray();
        for (int i = 1; i < len; i++) {
            if (chars[i - 1] == chars[i]) {
                count++;
            } else if (chars[i - 1] + 1 == chars[i]) {
                count++;
            } else if (chars[i - 1] == chars[i] + 1) {
                count++;
            }
        }

        if (count == 2) return 2;

        return count % 2 == 0 ? count / 2 : (count / 2 + 1);

    }

    public int minRotations(String s) {

        String[] arr = s.split("");

        int curr = 0;

        int count = 0;

        for (String a : arr) {
            int forward = 0;
            int backward = 0;

            int num = Integer.parseInt(a);
            int tempCurr = curr;
            while (tempCurr != num) {
                tempCurr++;
                if (tempCurr > 9) tempCurr = 0;
                forward++;
            }

            tempCurr = curr;
            while (tempCurr != num) {
                tempCurr--;
                if (tempCurr < 0) tempCurr = 9;
                backward++;
            }

            count += Math.min(forward, backward);
            curr = num;
        }

        return count;
    }


    public static List<List<Integer>> aggregateTimeSeries(int[][] series1, int[][] series2) {

        int series1Len = series1.length;
        int series2Len = series2.length;

        int startSeries1 = 0;
        int startSeries2 = 0;

        List<List<Integer>> ans = new ArrayList<>();

        Set<Integer> set = new TreeSet<>();
        for (int[] s : series1) set.add(s[0]);
        for (int[] s : series2) set.add(s[0]);

        for (int i : set) {
            int total = 0;

            if (startSeries1 < series1Len) {
                if (series1[startSeries1][0] == i) {
                    total += series1[startSeries1][1];
                    startSeries1 += 1;
                } else {
                    for (int i1 = startSeries1; i1 < series1Len; i1++) {
                        if (series1[i1][0] >= i) {
                            total += series1[i1][1];
                            break;
                        }
                    }
                }

            }

            if (startSeries2 < series2Len) {
                if (series2[startSeries2][0] == i) {
                    total += series2[startSeries2][1];
                    startSeries2 += 1;
                } else {
                    for (int i1 = startSeries2; i1 < series2Len; i1++) {
                        if (series2[i1][0] >= i) {
                            total += series2[i1][1];
                            break;
                        }
                    }
                }

            }
            ans.add(List.of(i, total));
        }


        return ans;


    }

    public static int minimumLength(String s) {


        String[] strings = s.split("");

        Map<String, Long> map = Arrays.stream(strings)
                .collect(Collectors.groupingBy(x -> x, Collectors.counting()));

        long count = 0;
        for (Map.Entry<String, Long> m : map.entrySet()) {
            if (m.getValue() > 2) {
                long val = m.getValue();
                while (val > 2) {
                    val -= 2;
                }

                count += val;
            } else {
                count += m.getValue();
            }
        }


        return (int) count;
    }

    public int[] rearrangeArray(int[] nums) {

        List<Integer> l = new ArrayList<>();
        Map<Integer, Long> map = Arrays.stream(nums).boxed()
                .collect(Collectors.groupingBy(x -> x, Collectors.counting()));

        while (!map.isEmpty()) {
            l.addAll(map.keySet().stream().sorted().toList());

            Set<Integer> keys = new HashSet<>(map.keySet());

            for (int key : keys) {
                if (map.get(key) - 1L == 0) map.remove(key);
                else map.put(key, map.get(key) - 1);
            }
        }

        return l.stream().mapToInt(x -> x).toArray();
    }


    public int countIntersectingIntervals(int[][] intervals) {

        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);

        int len = intervals.length;
        int count = 0;
        for (int i = 0; i < len; i++) {
            for (int j = i + 1; j < len; j++) {
                if (intervals[j][0] <= intervals[i][1]) {
                    count++;
                } else break;
            }
        }

        return count;

    }


    public int secondsBetweenTimes(String startTime, String endTime) {

        LocalTime start = LocalTime.parse(startTime);
        LocalTime end = LocalTime.parse(endTime);
        int s = start.toSecondOfDay();
        int e = end.toSecondOfDay();
        return (e - s);

    }

    public static int[][] cyclicShift(int n, int[][] grid, int[] rowShift, int[] colShift) {

        int[][] temp = new int[n][n];
        int currIndex = 0;
        for (int row : rowShift) {
            for (int i = 0; i < n; i++) {
                int index = (i - row + n) % n;
                temp[currIndex][index] = grid[currIndex][i];
            }

            currIndex++;
        }

        int[][] temp2 = new int[n][n];
        currIndex = 0;
        for (int col : colShift) {
            for (int i = 0; i < n; i++) {
                int index = (i - col + n) % n;
                temp2[index][currIndex] = temp[i][currIndex];
            }

            currIndex++;
        }

        return temp2;
    }


    public static int countRotations(String s, int k) {

        int count = 0;
        int mainCount = 0;

        count = check(s);

        if (count == k) mainCount += 1;
        String temp = s;
        int curr = 1;
        while (true) {
            if (curr >= s.length()) break;
            temp = temp.substring(1) + temp.charAt(0);

            count = check(temp);
            if (count == k) mainCount += 1;
            curr += 1;
        }


        return mainCount;


    }

    private static int check(String s) {
        int len = s.length();
        int count = 0;
        for (int i = 1; i < len; i++) {
            if (s.charAt(i) == s.charAt(i - 1)) {
                count++;
            }
        }
        return count;
    }

    public int countSpecialIntegers1(int[] nums) {

        Map<Integer, Integer> map = new HashMap<>();
        Map<Integer, List<Integer>> indexMap = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
            if (indexMap.containsKey(nums[i])) {
                indexMap.get(nums[i]).add(i);
            } else {
                List<Integer> temp = new ArrayList<>();
                temp.add(i);
                indexMap.put(nums[i], temp);
            }
        }

        return (int) map.entrySet()
                .stream()
                .filter(x -> x.getValue() == 3)
                .filter(x -> {
                    List<Integer> temp = indexMap.get(x.getKey());
                    //i2 - i1 = i3 - i2
                    int i1 = temp.get(0);
                    int i2 = temp.get(1);
                    int i3 = temp.get(2);

                    return i2 - i1 == i3 - i2;

                })
                .count();
    }


    public static int countRatioSubarrays(int[] nums, int a, int b) {

        double temp = (double) a / b;

        int len = nums.length;
        int count = 0;

        for (int i = 0; i < len; i++) {
            int even = 0;
            int odd = 0;
            for (int j = i; j < len; j++) {
                if (nums[j] % 2 == 0) {
                    even += 1;
                } else {
                    odd += 1;
                }

                double val = (double) even / odd;


                if (odd > 0 && val <= temp) {
                    count++;
                }
            }
        }
        return count;
    }

    public int minOperations(int n) {
        return (n * n) / 4;
    }


    public boolean asteroidsDestroyed(int mass, int[] asteroids) {

        Arrays.sort(asteroids);
        long tempMass = mass;
        for (int asteroid : asteroids) {
            if (tempMass >= asteroid) {
                tempMass += asteroid;
            } else {
                return false;
            }

        }
        return true;
    }

    public long subArrayRanges(int[] nums) {

        int len = nums.length;

        long rangeSum = 0;

        for (int i = 0; i < len; i++) {
            long min = nums[i];
            long max = nums[i];

            for (int j = i; j < len; j++) {
                min = Math.min(min, nums[j]);

                max = Math.max(max, nums[j]);

                rangeSum += max - min;
            }
        }

        return rangeSum;

    }

    public static long countCommas(long n) {
        /*
         * 0-9 -> 0
         * 10-99 -> 0
         * 100-999 -> 0
         * 1000-999999-> 1
         *1,000,000 - 999,999,999 -> 2
         * 1,000,000,000 - 999,999,999,999 ->3
         * 1,000,000,000,000 -> 999,999,999,999,999 -> 4
         * 1,000,000,000,000,000 -> 999,999,999,999,999,999 -> 5
         * */

        long count = 0;
        boolean flag = true;

        if (n <= 999) return 0;

        if (n < 999999) {
            count += (n - 999);
            flag = false;
        } else {
            count += 999999;
        }

        if (flag) {
            if (n < 999999999) {
                count += 2 * (n - 999999);
                flag = false;
            } else {
                count += 2 * 999999999;
            }

            if (flag) {
                if (n < 999999999999L) {
                    count += 3 * (n - 999999999);
                    flag = false;
                } else {
                    count += 3 * 999999999999L;
                }

                if (flag) {
                    if (n < 999999999999999L) {
                        count += 4 * (n - 999999999999L);
                        flag = false;
                    } else {
                        count += 4 * 999999999999999L;
                    }


                    if (flag) {
                        if (n < 999999999999999999L) {
                            count += 5 * (n - 999999999999999L);
                            flag = false;
                        } else {
                            count += 5 * 999999999999999999L;
                        }
                    }
                }
            }

        }
        return count;

    }

    public long maxTotalValue(int[] nums, int k) {

        int len = nums.length;
        Arrays.sort(nums);

        return ((long) nums[len - 1] - nums[0]) * (long) k;
    }

    public int longestSubarray(int[] nums) {

        int len = nums.length;

        if (len <= 2) return len;

        int currLen = 2;
        int maxLen = 2;
        for (int i = 2; i < len; i++) {
            if (nums[i - 2] + nums[i - 1] == nums[i]) {
                currLen += 1;
            } else {
                maxLen = Math.max(currLen, maxLen);
                currLen = 2;
            }
        }
        maxLen = Math.max(currLen, maxLen);
        return maxLen;
    }


    public boolean isPalindromic(String s) {

        char[] arr = s.toCharArray();

        StringBuilder stringBuilder = new StringBuilder();

        for (char c : arr) {

            String binary = String.format("%8s", Integer.toBinaryString(((int) c))).replace(' ', '0');
            stringBuilder.append(binary);
        }

        return stringBuilder.reverse().toString().equals(stringBuilder.toString());

    }

    public static boolean uniformArray(int[] nums1) {

        int min = Integer.MAX_VALUE;
        int evenCount = 0;

        for (int i : nums1) {
            min = Math.min(i, min);

            if (i % 2 == 0) {
                evenCount++;
            }
        }

        if (min % 2 != 0) return true;

        return evenCount == nums1.length;

    }


    public int countSpecialIntegers(int[] nums) {


        Map<Integer, Boolean> map = new HashMap<>();
        map.put(nums[0], true);
        int len = nums.length;
        int count = 1;

        for (int i = 1; i < len; i++) {
            if (nums[i] != nums[i - 1]) {

                if (map.containsKey(nums[i])) {
                    map.put(nums[i], false);
                    count -= 1;
                } else {
                    map.put(nums[i], true);
                    count += 1;
                }
            }
        }

        return (int) map.entrySet().stream().filter(Map.Entry::getValue).count();

    }

    public int minMirrorPairDistance(int[] nums) {

        Map<Integer, Integer> map = new HashMap<>();
        int result = Integer.MAX_VALUE;
        int len = nums.length;
        ;
        for (int i = 0; i < len; i++) {
            if (map.containsKey(nums[i])) {

                result = Math.min(result, i - map.get(nums[i]));
            }
            int r;
            for (r = 0; nums[i] > 0; nums[i] /= 10) {
                r = r * 10 + (nums[i] % 10);
            }
            map.put(r, i);
        }
        return result == Integer.MAX_VALUE ? -1 : result;

    }

    public int valueAfterKSeconds(int n, int k) {

        int MOD = 1000000007;
        int[] arr = new int[n];

        Arrays.fill(arr, 1);

        int index = 1;
        while (index <= k) {
            int sum = arr[0];
            for (int i = 1; i < n; i++) {
                sum = (sum + arr[i]) % MOD;
                arr[i] = sum;
            }
            index++;
        }

        return arr[n - 1];
    }

    public static int countSubmatrices(int[][] grid, int k) {

        int m = grid.length;
        int n = grid[0].length;

        int count = 0;

        boolean flag = true;

        int[][] sumGrid = new int[m][n];
        for (int i = 0; i < m; i++) {
            int tempSum = 0;
            for (int j = 0; j < n; j++) {
                if (i == 0) {
                    tempSum += grid[i][j];
                    sumGrid[i][j] = tempSum;
                    if (tempSum <= k) count++;
                } else {
                    if (j == 0) {
                        sumGrid[i][j] = grid[i][j] + sumGrid[i - 1][j];
                        tempSum += sumGrid[i][j];

                        if (tempSum <= k) count++;
                    } else {

                        tempSum = sumGrid[i][j - 1];
                        if (tempSum > k) {
                            flag = false;
                            break;
                        }
                        int tempI = i;
                        while (tempI >= 0) {
                            tempSum += grid[tempI][j];
                            tempI -= 1;

                        }
                        sumGrid[i][j] = tempSum;


                        if (tempSum <= k) count++;
                    }
                }
            }

        }

        return count;
    }

    public String[] createGrid(int m, int n) {
        String[] strings = new String[m];

        for (int i = 0; i < m; i++) {
            StringBuilder stringBuilder = new StringBuilder();
            for (int j = 0; j < n; j++) {
                if (i == 0) {
                    stringBuilder.append(".");
                } else if (j == n - 1) {
                    stringBuilder.append(".");
                } else {
                    stringBuilder.append("#");
                }
            }
            strings[i] = stringBuilder.toString();
        }
        return strings;
    }

    public long countFairPairs(int[] nums, int lower, int upper) {

        Arrays.sort(nums);
        long count = 0;
        int len = nums.length;
        for (int i = 0; i < len; i++) {
            for (int j = i + 1; j < len; j++) {
                int temp = nums[i] + nums[j];
                if (temp >= lower && temp <= upper) {
                    count += 1;
                }

                if (temp > upper) {
                    break;
                }
            }
        }

        return count;

    }


    public static int nearestDrone(int[][] drones, int[] target) {

        int ans = -1;
        int smallestDist = Integer.MAX_VALUE;
        int len = drones.length;
        for (int i = 0; i < len; i++) {
            int dist = Math.abs(drones[i][0] - target[0]) + Math.abs(drones[i][1] - target[1]);
            if (dist <= drones[i][2]) {
                if (smallestDist > dist) {
                    smallestDist = dist;
                    ans = i;
                }
            }
        }

        return ans;

    }

    public int countValidPrefixes(String s) {

        char[] crr = s.toCharArray();
        int oneCount = 0;
        int zeroCount = 0;
        int len = s.length();

        int prefixCount = 0;

        for (int i = 0; i < len; i++) {
            if (crr[i] == '0') zeroCount += 1;
            if (crr[i] == '1') oneCount += 1;

            if (zeroCount != 0 && oneCount != 0) {
                if ((zeroCount == oneCount) || Math.abs(zeroCount - oneCount) == 1) {
                    prefixCount++;
                }
            }
        }

        return prefixCount + 1;
    }

    public static int largestInteger(int n, int s) {

        int start = 0;
        int end = switch (n) {
            case 1 -> 9;
            case 2 -> 99;
            case 3 -> 999;
            case 4 -> 9999;
            case 5 -> 99999;
            default -> 0;
        };

        int max = -1;
        for (int i = start; i <= end; i += 1) {
            boolean flag = true;
            int temp = 0;
            int tempI = i;
            while (tempI != 0) {
                temp += tempI % 10;
                tempI /= 10;
                if (temp > s) {
                    flag = false;
                    break;
                }
            }

            if (flag && temp == s) {
                max = i;
            }
        }

        return max;

    }


    public static long maxPairStrength(int[] nums) {

        long max = Integer.MIN_VALUE;
        int len = nums.length;
        for (int i = 0; i < len; i++) {
            for (int j = i + 1; j < len; j++) {
                long gcd = gcd(nums[i], nums[j]);
                long tem = ((long) nums[i] * nums[j]) / (gcd * gcd);
                max = Math.max(max, tem);

            }
        }

        return max;


    }


    private static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public int elevatorRequests(int n, int[] requests) {

        int sum = 0;
        int len = requests.length;

        for (int i = 0; i < len; i++) {
            if (i == 0) {
                sum += requests[i];
            } else {
                sum += Math.abs(requests[i] - requests[i - 1]);
            }
        }

        return sum;
    }

    public static long maxAlternatingSum(int[] nums) {

        int len = nums.length;
        int[] absNum = new int[len];
        for (int i = 0; i < len; i++) {
            absNum[i] = Math.abs(nums[i]);
        }

        Arrays.sort(absNum);

        int lastIndex = len - 1;
        int startIndex = 0;

        long sum = 0;

        while (startIndex < lastIndex) {
            sum += ((long) absNum[lastIndex] * absNum[lastIndex]) - ((long) absNum[startIndex] * absNum[startIndex]);
            startIndex++;
            lastIndex--;
        }

        if (len % 2 != 0) {
            int mid = len / 2;
            sum += ((long) absNum[mid] * absNum[mid]);
        }

        return sum;

    }

    public static int[] resultsArray(int[] nums, int k) {

        int len = nums.length;
        List<Integer> l = new ArrayList<>();

        for (int i = 0; i < len; i++) {
            if (i + k <= len) {
                if (checkSorted(Arrays.copyOfRange(nums, i, i + k)) && checkConsecutive(Arrays.copyOfRange(nums, i, i + k))) {
                    l.add(nums[i + k - 1]);
                } else {

                    l.add(-1);
                }
            }
        }
        return l.stream().mapToInt(x -> x).toArray();
    }

    private static boolean checkSorted(int[] ints) {

        int len = ints.length;

        for (int i = 1; i < len; i++) {
            if (ints[i - 1] > ints[i]) {
                return false;
            }
        }

        return true;
    }

    private static boolean checkConsecutive(int[] ints) {

        int len = ints.length;

        for (int i = 1; i < len; i++) {
            if (Math.abs(ints[i - 1] - ints[i]) != 1) return false;
        }

        return true;
    }

    class Solution {
        public static int getNumberOfBacklogOrders(int[][] orders) {

            PriorityQueue<int[]> buyPq = new PriorityQueue<>((a, b) -> b[0] - a[0]);
            PriorityQueue<int[]> sellPq = new PriorityQueue<>((a, b) -> a[0] - b[0]);

            //0 -> bug
            //1 -> sell


            for (int[] order : orders) {
                if (order[2] == 0) {
                    if (sellPq.isEmpty()) {
                        buyPq.offer(order);
                    } else {
                        int[] peekSell = sellPq.peek();
                        int remainingQty = order[1];
                        while (peekSell != null && remainingQty != 0) {

                            if (peekSell[0] <= order[0]) {
                                if (peekSell[1] > remainingQty) {
                                    sellPq.poll();
                                    sellPq.offer(new int[]{peekSell[0], peekSell[1] - remainingQty, peekSell[2]});
                                    remainingQty = 0;
                                    break;

                                } else if (peekSell[1] == remainingQty) {
                                    sellPq.poll();
                                    remainingQty = 0;
                                    break;

                                } else {
                                    remainingQty -= peekSell[1];
                                    sellPq.poll();
                                    peekSell = sellPq.peek();

                                }
                            } else {
                                buyPq.offer(new int[]{order[0], remainingQty, order[2]});
                                remainingQty = 0;
                                break;
                            }
                        }
                        if (remainingQty != 0) {
                            buyPq.offer(new int[]{order[0], remainingQty, order[2]});
                        }
                    }
                } else {


                    if (buyPq.isEmpty()) {
                        sellPq.offer(order);
                    } else {
                        int[] peekBuy = buyPq.peek();
                        int remainingQty = order[1];
                        while (peekBuy != null && remainingQty > 0) {

                            if (peekBuy[0] >= order[0]) {
                                if (peekBuy[1] > remainingQty) {
                                    buyPq.poll();
                                    buyPq.offer(new int[]{peekBuy[0], peekBuy[1] - remainingQty, peekBuy[2]});
                                    remainingQty = 0;
                                    break;

                                } else if (peekBuy[1] == remainingQty) {
                                    buyPq.poll();
                                    remainingQty = 0;
                                    break;

                                } else {
                                    remainingQty -= peekBuy[1];
                                    buyPq.poll();
                                    peekBuy = buyPq.peek();
                                }
                            } else {
                                sellPq.offer(new int[]{order[0], remainingQty, order[2]});
                                remainingQty = 0;
                                break;
                            }
                        }
                        if (remainingQty != 0) {
                            sellPq.offer(new int[]{order[0], remainingQty, order[2]});
                        }
                    }
                }
            }

            //return buyPq.size() + sellPq.size();

            long count = 0;
            long MOD = 1_000_000_007L;

            for (int[] a : buyPq) {
                count += a[1];
            }


            for (int[] a : sellPq) {
                count += a[1];
            }

            return (int) (count % MOD);
        }
    }

    public static int maxFreq(String s, int maxLetters, int minSize, int maxSize) {

        int len = s.length();

        int count = 0;

        List<String> list = new ArrayList<>();

        for (int i = 0; i < len; i++) {
            Set<Character> set = new HashSet<>();
            int size = 0;
            StringBuilder stringBuilder = new StringBuilder();
            for (int j = i; j < len; j++) {


                if (size >= minSize && size <= maxSize) {
                    if (set.size() <= maxLetters) {
                        list.add(stringBuilder.toString());
                        count++;
                    } else {
                        break;
                    }

                }
                if (size > maxSize) {
                    break;
                }

                stringBuilder.append(s.charAt(j));
                set.add(s.charAt(j));
                size++;
            }

            if (size >= minSize && size <= maxSize && set.size() <= maxLetters) {
                list.add(stringBuilder.toString());
            }
        }

        System.out.println(list);

        if (list.isEmpty()) return 0;

        return Math.toIntExact(list.stream()
                .filter(x -> x.length() >= minSize && x.length() <= maxSize)
                .collect(Collectors.groupingBy(x -> x, Collectors.counting()))
                .entrySet()
                .stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .findFirst()
                .get().getValue());


        //return count;

    }

    public static int halveArray(int[] nums) {

        PriorityQueue<Double> priorityQueue = new PriorityQueue<>(Collections.reverseOrder());
        double sum = 0;
        for (int i : nums) {
            priorityQueue.offer((double) i);
            sum += i;
        }

        int count = 0;
        double k = 0;


        while (sum - k > sum / 2) {
            double temp = priorityQueue.poll();
            k += temp / 2;
            priorityQueue.offer(temp / 2);
            count++;
        }
        return count + 1;
    }

    public int halveArray1(int[] nums) {
        double s = 0, k = 0;
        int i = 0;
        PriorityQueue<Double> pq = new PriorityQueue<>(Collections.reverseOrder());
        for (int x : nums) {
            pq.offer((double) x);
            s += x;
        }
        while (s - k > s / 2) {
            double x = pq.poll();
            k += x / 2;
            pq.offer(x / 2);
            i++;
        }
        return i;
    }

    public String repeatLimitedString(String s, int repeatLimit) {

        Map<String, Long> map = Arrays.stream(s.split("")).collect(Collectors
                .groupingBy(x -> x, Collectors.counting()));

        List<String> list = map.keySet().stream().sorted(Collections.reverseOrder()).toList();

        return null;


    }

    static class Transaction {
        String name;
        int time;
        int amount;
        String city;

        public Transaction(String trans) {
            String[] srr = trans.split(",");
            this.name = srr[0];
            this.time = Integer.parseInt(srr[1]);
            this.amount = Integer.parseInt(srr[2]);
            this.city = srr[3];
        }
    }


    public static List<String> invalidTransactions(String[] transactions) {

        Map<String, List<Transaction>> map = new HashMap<>();

        for (String l : transactions) {
            Transaction transaction = new Transaction(l);
            if (map.containsKey(transaction.name)) {
                map.get(transaction.name).add(transaction);
            } else {
                List<Transaction> l1 = new ArrayList<>();
                l1.add(transaction);
                map.put(transaction.name, l1);
            }
        }

        List<String> inValid = new ArrayList<>();

        for (String trans : transactions) {
            Transaction transaction = new Transaction(trans);

            if (!isValid(transaction, map.getOrDefault(transaction.name, new ArrayList<>()))) {
                inValid.add(trans);
            }
        }


        return inValid;

    }

    private static boolean isValid(Transaction transaction, List<Transaction> list) {
        if (transaction.amount > 1000) {
            return false;
        }

        for (Transaction transaction1 : list) {
            if (Math.abs(transaction1.time - transaction.time) <= 60 && !transaction1.city.equals(transaction.city)) {
                return false;
            }
        }
        return true;
    }
}
