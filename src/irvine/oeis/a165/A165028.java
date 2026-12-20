package irvine.oeis.a165;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A165028 Consider the base-4 Kaprekar map x-&gt;K(x) described in A165012. Sequence gives the smallest number that belongs to a cycle of length n under repeated iteration of this map, or -1 if there is no cycle of length n.
 * @author Georg Fischer
 */
public class A165028 extends LambdaSequence {

  /**
   * Construct the sequence.
   * @param base digit base
   */
  protected A165028(final int base) {
    // Every image is divisible by base - 1. Search for witnesses only:
    // failing to find a cycle is not a proof of nonexistence.
    super(1, n -> {
      for (Z k = Z.ZERO; ; k = k.add(base - 1)) {
        Z x = k;
        for (long j = 1; j <= n; ++j) {
          x = Functions.DIGIT_SORT_DESCENDING.z(base, x).subtract(Functions.DIGIT_SORT_ASCENDING.z(base, x));
          if (x.compareTo(k) <= 0) {
            if (j == n && x.equals(k)) {
              return k;
            }
            break;
          }
        }
      }
    });
  }

  /** Construct the sequence. */
  public A165028() {
    this(4);
  }
}
