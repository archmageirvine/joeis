package irvine.oeis.a182;

import irvine.math.z.Z;
import irvine.oeis.recur.BinomialBasisExpansion;

/**
 * A182951 G.f.: 1/(1-x) = Sum_{n&gt;=0} a(n)*x^n/(1+x)^(n^2+n).
 * @author Gregory Morse
 */
public class A182951 extends BinomialBasisExpansion {

  /** Construct the sequence. */
  public A182951() {
    super(0, n -> Z.valueOf(n * (n + 1L)), false, n -> true);
  }
}
