package irvine.oeis.a331;

import irvine.math.z.Z;
import irvine.oeis.a241.A241909;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A331601 a(n) = A002487(A241909(n)).
 * @author Gregory Morse
 */
public class A331601 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A331601() {
    super(new A241909(), A331601::stern);
  }

  private static Z stern(final Z n) {
    // Keep consecutive terms of Stern's sequence as the index bits are read.
    Z a = Z.ZERO;
    Z b = Z.ONE;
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
