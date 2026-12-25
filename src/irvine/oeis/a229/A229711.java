package irvine.oeis.a229;

import irvine.math.z.Z;
import irvine.oeis.recur.BinomialBasisExpansion;

/**
 * A229711 G.f.: Sum_{n&gt;=0} a(n)*x^n / (1+x)^(n^3) = x.
 * @author Gregory Morse
 */
public class A229711 extends BinomialBasisExpansion {

  /** Construct the sequence. */
  public A229711() {
    super(1, n -> Z.valueOf(n).pow(3), false, n -> n == 1);
  }
}
