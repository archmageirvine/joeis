package irvine.oeis.a177;

import irvine.math.z.Z;
import irvine.oeis.recur.BinomialBasisExpansion;

/**
 * A177450 G.f.: Sum_{n&gt;=0} a(n)*x^n/(1+x)^(n^2+n) = 1+x.
 * @author Gregory Morse
 */
public class A177450 extends BinomialBasisExpansion {

  /** Construct the sequence. */
  public A177450() {
    super(0, n -> Z.valueOf(n * (n + 1L)), false, n -> n <= 1);
  }
}
