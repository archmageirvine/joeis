package irvine.oeis.a133;

import irvine.math.z.Z;
import irvine.oeis.recur.BinomialBasisExpansion;

/**
 * A133316 G.f.: 1/(1-x) = Sum_{n&gt;=0} a(n)*x^n/(1+x)^(n^2).
 * @author Gregory Morse
 */
public class A133316 extends BinomialBasisExpansion {

  /** Construct the sequence. */
  public A133316() {
    super(0, n -> Z.valueOf((long) n * n), false, n -> true);
  }
}
