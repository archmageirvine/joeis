package irvine.oeis.a182;

import irvine.math.z.Z;
import irvine.oeis.recur.BinomialBasisExpansion;

/**
 * A182952 G.f.: 1/(1-x) = Sum_{n&gt;=0} a(n)*x^n/(1+x)^(n*(3*n-1)/2).
 * @author Gregory Morse
 */
public class A182952 extends BinomialBasisExpansion {

  /** Construct the sequence. */
  public A182952() {
    super(0, n -> Z.valueOf(n * (3L * n - 1) / 2), false, n -> true);
  }
}
