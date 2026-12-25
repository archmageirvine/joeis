package irvine.oeis.a137;

import irvine.math.z.Z;
import irvine.oeis.recur.BinomialBasisExpansion;

/**
 * A137157 G.f.: 1 = Sum_{n&gt;=0} a(n)*x^n/(1+x)^(2*2^n).
 * @author Gregory Morse
 */
public class A137157 extends BinomialBasisExpansion {

  /** Construct the sequence. */
  public A137157() {
    super(0, n -> Z.ONE.shiftLeft(n + 1), false, n -> n == 0);
  }
}
