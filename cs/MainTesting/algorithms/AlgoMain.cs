using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace MainTesting.algorithms
{
    internal class AlgoMain
    {

        private void combo(int start, int[] candidates, int target, List<List<int>> result, List<int> current)
        {
            if (target == 0)
            {
                result.Add(new List<int>(current));
                return;
            }

            for (int i = start; i < candidates.Length; i++)
            {
                if (i > start && candidates[i] == candidates[i -1]) { continue; }
                if (candidates[i] > target) {  break; }

                current.Add(candidates[i]);
                combo(i+1, candidates, target - candidates[i], result, current);
                current.RemoveAt(current.Count - 1);
            }
        }

        public List<List<int>> comboSum2(int[] candidates, int target)
        {
            List<List<int>> result = new List<List<int>>();
            Array.Sort(candidates);
            combo(0, candidates, target, result, new List<int>());
            return result;
        }

        private void printList(IList<string> ls)
        {
            string res = "";
            foreach (string i in ls)
            {
                res += i.ToString() + " ";
            }
            Console.WriteLine(res);
        }

        private void printArr(int[] ls)
        {
            string res = "";
            foreach (int i in ls)
            {
                res += i.ToString() + " ";
            }
            Console.WriteLine(res);
        }

        private void backPhoneCombo()
        {

        }

        private int[] twoSums(int[] nums, int target)
        {
            List<int> result = new List<int>();
            Dictionary<int, int> tracker = new Dictionary<int, int>();
            for (int i = 0; i < nums.Length; i++)
            {
                int diff = target - nums[i];
                if (tracker.ContainsKey(diff))
                {
                    return new int[] { tracker.GetValueOrDefault(diff), i };
                } else
                {
                    tracker.Add(nums[i], i);
                }
            }
            return [];
        }
        private Dictionary<char, IList<char>> numberMapper = new Dictionary<char, IList<char>>();
        private void phoneComboBack(string digits, int idx, IList<string> res, StringBuilder current)
        {
            
            if (current.Length == digits.Length)
            {
                res.Add(current.ToString());
                return;
            }
            char currentChar = digits[idx];
            IList<char> toCombine = this.numberMapper.GetValueOrDefault(currentChar);
            for (int i = 0; i < toCombine.Count; i++)
            {
                current.Append(toCombine[i]);
                this.phoneComboBack(digits, idx + 1, res, current);
                current.Remove(current.Length - 1, 1);
            }
        }
        private IList<string> phoneCombo(string digits)
        {
            this.numberMapper.Add('2', new List<char>() { 'a', 'b', 'c' });
            this.numberMapper.Add('3', new List<char>() { 'd', 'e', 'f' });
            this.numberMapper.Add('4', new List<char>() { 'g', 'h', 'i' });
            this.numberMapper.Add('5', new List<char>() { 'j', 'k', 'l' });
            this.numberMapper.Add('6', new List<char>() { 'm', 'n', 'o' });
            this.numberMapper.Add('7', new List<char>() { 'p', 'q', 'r', 's' });
            this.numberMapper.Add('8', new List<char>() { 't', 'u', 'v' });
            this.numberMapper.Add('9', new List<char>() { 'w', 'x', 'y', 'z' });
            IList<string> result = new List<string>();
            if (digits.Length == 0)
            {
                return result;
            }
            this.phoneComboBack(digits, 0, result, new StringBuilder());
            return result;
        }

        public bool helper(char[][] board, int row, int col, string word, int pos)
        {
            if (row >= board.Length || row < 0 ||
                col >= board[0].Length || col < 0 ||
                pos >= word.Length ||
                board[row][col] != word[pos])
            {
                return false;
            }
            return true && (
                helper(board, row + 1, col, word, pos + 1) ||
                helper(board, row - 1, col, word, pos + 1) ||
                helper(board, row, col + 1, word, pos + 1) ||
                helper(board, row, col - 1, word, pos + 1)
            );
        }

        public IList<string> FindWords(char[][] board, string[] words)
        {
            IList<string> results = new List<string>();
            for (int i = 0; i < words.Length; i++)
            {
                string word = words[i];
                bool res = this.helper(board, 0, 0, word, 0);
                if (res)
                {
                    results.Add(word);
                }
            };
            return results;
        }

        static void Main(string[] args)
        {
            Console.WriteLine("Hello from Algo");
            AlgoMain algoMain = new AlgoMain();
            //foreach (List<int> ls in algoMain.comboSum2([10, 1, 2, 7, 6, 1, 5], 8))
            //{
            //    algoMain.printList(ls);
            //}
            //algoMain.printArr(algoMain.twoSums(new int[] { 2, 7, 11, 15 }, 17));
            //algoMain.printList(algoMain.phoneCombo("26"));
            algoMain.printList(algoMain.FindWords([['o', 'a', 'a', 'n'], ['e', 't', 'a', 'e'], ['i', 'h', 'k', 'r'], ['i', 'f', 'l', 'v']], ["oath", "pea", "eat", "rain"]));
        }
    }
}
