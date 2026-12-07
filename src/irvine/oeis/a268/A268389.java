package irvine.oeis.a268;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A268389 a(n) = greatest k such that polynomial (X+1)^k divides the polynomial (in polynomial ring GF(2)[X]) that is encoded in the binary expansion of n. (See the comments for details).
 * is encoded in the binary expansion of n. (See the comments for details).
 * @author Gregory Morse
 */
public class A268389 extends Sequence1 {

  /** Construct the sequence. */
  public A268389() {
    super();
  }

  private long mN;

  @Override
  public Z next() {
    Z n = Z.valueOf(++mN);
    int count = 0;
    while (true) {
      final Z[] qr = BinaryPolynomial.divideAndRemainder(n, Z.THREE);
      if (!qr[1].isZero()) {
        return Z.valueOf(count);
      }
      ++count;
      n = qr[0];
    }
  }
}
