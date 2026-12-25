package irvine.oeis.a172;

import irvine.math.z.Z;
import irvine.oeis.recur.BinomialBasisExpansion;

/**
 * A172402 G.f.: 1/(1-x) = Sum_{n&gt;=0} a(n)*x^n/(1+x)^(2^(n+1)-2).
 * @author Gregory Morse
 */
public class A172402 extends BinomialBasisExpansion {

  /** Construct the sequence. */
  public A172402() {
    super(0, n -> Z.ONE.shiftLeft(n + 1).subtract(2), false, n -> true);
  }
}
