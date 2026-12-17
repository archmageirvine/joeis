package irvine.oeis.a020;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A020951 a(2n+1)=a(n), a(2n)=a(n)+a(n-1).
 * @author Sean A. Irvine
 */
public class A020951 extends LambdaSequence {

  protected A020951(final long first, final long second) {
    super(n -> term(n, first, second));
  }

  /** Construct the sequence. */
  public A020951() {
    this(1, 0);
  }

  private static Z term(final long n, final long first, final long second) {
    if (n < 2) {
      return Z.valueOf(n == 0 ? first : second);
    }
    // Start with a(1), a(2) or a(2), a(3), then track a(k-1), a(k) for each prefix k.
    final long mask = Long.highestOneBit(n) >>> 1;
    final Z odd = Z.valueOf(second);
    final Z even = Z.valueOf(first).add(odd);
    Z left = (n & mask) == 0 ? odd : even;
    Z right = (n & mask) == 0 ? even : odd;
    for (long bit = mask >>> 1; bit != 0; bit >>>= 1) {
      if ((n & bit) == 0) {
        right = left.add(right);
      } else {
        left = left.add(right);
      }
    }
    return right;
  }
}
