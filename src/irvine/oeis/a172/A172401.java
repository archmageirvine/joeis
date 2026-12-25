package irvine.oeis.a172;

import irvine.math.z.Z;
import irvine.oeis.recur.BinomialBasisExpansion;

/**
 * A172401 G.f.: 1/(1-x) = Sum_{n&gt;=0} a(n)*x^n/(1+x)^(2^n-1).
 * @author Gregory Morse
 */
public class A172401 extends BinomialBasisExpansion {

  /** Construct the sequence. */
  public A172401() {
    super(0, n -> Z.ONE.shiftLeft(n).subtract(1), false, n -> true);
  }
}
