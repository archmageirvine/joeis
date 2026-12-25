package irvine.oeis.a182;

import irvine.math.z.Z;
import irvine.oeis.recur.BinomialBasisExpansion;

/**
 * A182956 G.f.: 1/(1-x) = Sum_{n&gt;=0} a(n)*x^n/(1+x)^(n*(3*n+1)/2).
 * @author Gregory Morse
 */
public class A182956 extends BinomialBasisExpansion {

  /** Construct the sequence. */
  public A182956() {
    super(0, n -> Z.valueOf(n * (3L * n + 1) / 2), false, n -> true);
  }
}
