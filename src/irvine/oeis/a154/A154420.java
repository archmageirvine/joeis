package irvine.oeis.a154;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a060.A060187;

/**
 * A154420 Maximal coefficient of MacMahon polynomial (cf. A060187) p(x,n)=2^n*(1 - x)^(n + 1)* LerchPhi[x, -n, 1/2]; that is, a(n) = Max(coefficients(p(x,n))).
 * @author Gregory Morse
 */
public class A154420 extends LambdaSequence {

  private A154420(final A060187 triangle) {
    super(0, n -> triangle.a(n + 1, n / 2 + 1));
  }

  /** Construct the sequence. */
  public A154420() {
    this(new A060187());
  }
}
