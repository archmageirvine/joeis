package irvine.oeis.a162;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A162750 The a(n)-th (odd) binary palindrome is A162749(n).
 * @author Gregory Morse
 */
public class A162750 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A162750() {
    super(1, new A162749(), A162750::index);
  }

  private static Z index(final Z n) {
    final int lower = n.bitLength() / 2;
    return Z.ONE.shiftLeft(lower).subtract(1).add(n.shiftRight(lower));
  }
}
