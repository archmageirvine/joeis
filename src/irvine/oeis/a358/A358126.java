package irvine.oeis.a358;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A358126 Replace 2^k in binary expansion of n with 2^(2^k).
 * @author Gregory Morse
 */
public class A358126 extends LambdaSequence {

  /** Construct the sequence. */
  public A358126() {
    super(0, A358126::balloon);
  }

  private static Z balloon(final long n) {
    Z k = Z.ZERO;
    for (long t = n; t != 0; t &= t - 1) {
      k = k.setBit(Math.toIntExact(1L << Long.numberOfTrailingZeros(t)));
    }
    return k;
  }
}
