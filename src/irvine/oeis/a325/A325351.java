package irvine.oeis.a325;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.HeinzWords;

/**
 * A325351 Heinz number of the augmented differences of the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A325351 extends HeinzWords {

  /** Construct the sequence. */
  public A325351() {
    super(p -> encode(p, false));
  }

  /**
   * Encode the consecutive differences shifted by one.
   * @param p partition
   * @param append add one to the final part
   * @return Heinz number of the differences
   */
  protected static Z encode(final int[] p, final boolean append) {
    if (p.length == 0) {
      return Z.ONE;
    }
    Z result = Functions.PRIME.z(p[p.length - 1] + (append ? 1L : 0L));
    for (int k = 1; k < p.length; ++k) {
      result = result.multiply(Functions.PRIME.z(1L + p[k - 1] - p[k]));
    }
    return result;
  }
}
