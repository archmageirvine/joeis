package irvine.oeis.a325;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.HeinzWords;

/**
 * A325352 Heinz number of the differences plus one of the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A325352 extends HeinzWords {

  /** Construct the sequence. */
  public A325352() {
    super(A325352::encode);
  }

  private static Z encode(final int[] p) {
    Z result = Z.ONE;
    for (int k = 1; k < p.length; ++k) {
      result = result.multiply(Functions.PRIME.z(1L + p[k - 1] - p[k]));
    }
    return result;
  }
}
