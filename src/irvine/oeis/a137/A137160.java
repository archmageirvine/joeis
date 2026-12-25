package irvine.oeis.a137;

import irvine.math.z.Z;
import irvine.oeis.recur.BinomialBasisExpansion;

/**
 * A137160 G.f.: 1 = Sum_{n&gt;=0} a(n)*x^n*(1-x)/(1+x)^(2^n).
 * @author Gregory Morse
 */
public class A137160 extends BinomialBasisExpansion {

  /** Construct the sequence. */
  public A137160() {
    super(0, n -> Z.ONE.shiftLeft(n), true, n -> n == 0);
  }
}
