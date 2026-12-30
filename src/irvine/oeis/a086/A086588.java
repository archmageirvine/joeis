package irvine.oeis.a086;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.set.IntegerPermutation;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A086588 Number of cycles in range [A014137(n-1)..A014138(n-1)] of permutations A072088/A072089.
 * @author Gregory Morse
 */
public class A086588 extends Sequence0 {

  private int mN = -1;

  // Cycle statistics are invariant under relabeling. Encode each degree d
  // as d ones and a zero (last zero implicit), giving a balanced word.
  private static int enumerate(final long[] words, final int k, final int ones, final int zeros, final long word) {
    if (zeros == 0) {
      words[k] = word;
      return k + 1;
    }
    final int next = zeros > ones ? enumerate(words, k, ones, zeros - 1, word << 1) : k;
    return ones > 0 ? enumerate(words, next, ones - 1, zeros, (word << 1) + 1) : next;
  }

  private static long preorder(final int[] first, final int node, final long word) {
    final int d = first[node + 1] - first[node];
    long result = ((word << d) + (1L << d) - 1) << 1;
    for (int k = first[node]; k < first[node + 1]; ++k) {
      result = preorder(first, k, result);
    }
    return result;
  }

  protected Z statistic(final int[] p) {
    return Z.valueOf(IntegerPermutation.toCycles(p).size());
  }

  @Override
  public Z next() {
    final long[] words = new long[Functions.CATALAN.i(++mN)];
    enumerate(words, 0, mN, mN, 0);
    final int[] p = new int[words.length];
    final int[] first = new int[mN + 2];
    for (int i = 0; i < words.length; ++i) {
      // Read the child ranges in breadth-first order, then traverse in preorder.
      int child = 1;
      int node = 0;
      first[node++] = child;
      for (int bit = 2 * mN - 1; bit >= 0; --bit) {
        if ((words[i] & (1L << bit)) == 0) {
          first[node++] = child;
        } else {
          ++child;
        }
      }
      first[node] = child;
      p[i] = Arrays.binarySearch(words, preorder(first, 0, 0) >>> 1);
    }
    return statistic(p);
  }
}
