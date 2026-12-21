package irvine.oeis.a382;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.CompositionParts;
import irvine.oeis.LambdaSequence;

/**
 * A382771 Number of ways to permute the prime indices of n so that the run-lengths are all different.
 * @author Gregory Morse
 */
public class A382771 extends LambdaSequence {

  /**
   * Count permutations by choosing successive runs of unused lengths.
   * @param counts letter multiplicities
   * @return number of words with distinct run lengths
   */
  public static Z distinct(final int[] counts) {
    return count(counts, -1, new boolean[Arrays.stream(counts).sum() + 1]);
  }

  private static Z count(final int[] counts, final int last, final boolean[] used) {
    Z total = Z.ZERO;
    boolean empty = true;
    for (int j = 0; j < counts.length; ++j) {
      final int c = counts[j];
      if (c != 0) {
        empty = false;
        if (j != last) {
          for (int k = 1; k <= c; ++k) {
            if (!used[k]) {
              counts[j] -= k;
              used[k] = true;
              total = total.add(count(counts, j, used));
              used[k] = false;
              counts[j] = c;
            }
          }
        }
      }
    }
    return empty ? Z.ONE : total;
  }

  /** Construct the sequence. */
  public A382771() {
    super(1, n -> distinct(CompositionParts.primeExponents(Z.valueOf(n))));
  }
}
