package irvine.oeis.a146;

import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * A146881 A symmetrical triangle sequence of coefficients : p(x,n)=If[n == 0, 1, (x + 1)^n + Sum[(1 + Mod[Binomial[n, m], 4])*x^m*(1 + x^(n - 2*m)), {m, 1, n - 1}]].
 * @author Gregory Morse
 */
public class A146881 extends A146765 {

  /** Construct the sequence. */
  public A146881() {
    super(n -> 0, (n, k) -> Z.valueOf(1 + Binomial.binomial(n, k).mod(4)));
  }
}
