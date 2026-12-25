package irvine.oeis.a172;

import irvine.math.z.Z;
import irvine.oeis.recur.BinomialBasisExpansion;

/**
 * A172403 G.f.: 1/(1-x) = Sum_{n&gt;=0} a(n)*x^n/(1+x)^(2^(n+2)-4).
 * @author Gregory Morse
 */
public class A172403 extends BinomialBasisExpansion {

  /** Construct the sequence. */
  public A172403() {
    super(0, n -> Z.ONE.shiftLeft(n + 2).subtract(4), false, n -> true);
  }
}
