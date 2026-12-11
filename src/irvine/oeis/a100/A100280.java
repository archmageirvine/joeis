package irvine.oeis.a100;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A100280 Inverse permutation to A099896.
 * @author Gregory Morse
 */
public class A100280 extends CachedSequence {

  /** Construct the sequence. */
  public A100280() {
    super(0, A100280::inverse);
  }

  private static Z inverse(final Z n) {
    // (1 + t + t^2)(1 + t) = 1 + t^3 for the right shift t over GF(2).
    Z result = n.xor(n.shiftRight(1));
    for (long shift = 3; shift < n.bitLength(); shift *= 2) {
      result = result.xor(result.shiftRight((int) shift));
    }
    return result;
  }
}
