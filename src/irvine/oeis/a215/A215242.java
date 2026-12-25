package irvine.oeis.a215;

import irvine.math.z.Z;
import irvine.oeis.recur.BinomialBasisExpansion;

/**
 * A215242 G.f.: 1 = Sum_{n&gt;=0} a(n)*x^n/(1+x)^((n+2)^2).
 * @author Gregory Morse
 */
public class A215242 extends BinomialBasisExpansion {

  /** Construct the sequence. */
  public A215242() {
    super(0, n -> Z.valueOf(n + 2L).square(), false, n -> n == 0);
  }
}
