package irvine.oeis.a218;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A218297 E.g.f.: Sum_{n&gt;=0} (n^2)^n * cosh(n^2*x) * x^n/n!.
 * @author Gregory Morse
 */
public class A218297 extends LambdaSequence {

  /** Construct the sequence. */
  public A218297() {
    super(0, n -> Integers.SINGLETON.sum(0, n / 2, k -> Binomial.binomial(n, 2 * k).multiply(Z.valueOf(n - 2L * k).pow(2 * n))));
  }
}
