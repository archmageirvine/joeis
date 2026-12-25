package irvine.oeis.a331;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A331600 a(n) = A002487(A331595(n)).
 * @author Gregory Morse
 */
public class A331600 extends SimpleTransformSequence {
  /** Construct the sequence. */
  public A331600() {
    super(1, new A331595(), A331600::stern);
  }

  private static Z stern(final Z n) {
    Z a = Z.ZERO;
    Z b = Z.ONE;
    // Keep the consecutive Stern values for the binary prefix read so far.
    for (int k = n.bitLength() - 1; k >= 0; --k) {
      if (n.testBit(k)) {
        a = a.add(b);
      } else {
        b = a.add(b);
      }
    }
    return a;
  }
}
