package irvine.oeis.a247;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A247649 Number of terms in expansion of f^n mod 2, where f = 1/x^2 + 1/x + 1 + x + x^2 mod 2.
 * @author Gregory Morse
 */
public class A247649 extends Sequence0 {

  private Z mPolynomial = Z.ONE;

  @Override
  public Z next() {
    final Z p = mPolynomial;
    final Z pair = p.xor(p.shiftLeft(1));
    mPolynomial = pair.xor(pair.shiftLeft(2)).xor(p.shiftLeft(4));
    return Z.valueOf(p.bitCount());
  }
}
