package irvine.oeis.a385;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.HeinzWords;

/**
 * A385216 Greatest Heinz number of a sparse submultiset of the prime indices of n, where a multiset is sparse iff 1 is not a first difference.
 * @author Gregory Morse
 */
public class A385216 extends HeinzWords {

  /** Construct the sequence. */
  public A385216() {
    super(A385216::maximum);
  }

  private static Z maximum(final int[] p) {
    Z last = Z.ONE;
    Z before = Z.ONE;
    for (int k = 0; k < p.length;) {
      int j = k + 1;
      while (j < p.length && p[j] == p[k]) {
        ++j;
      }
      final Z take = k > 0 && p[k - 1] - p[k] == 1 ? before : last;
      final Z best = last.max(take.multiply(Functions.PRIME.z(p[k]).pow(j - k)));
      before = last;
      last = best;
      k = j;
    }
    return last;
  }
}
