package irvine.oeis.a206;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.FromLogDerivative;

/**
 * A206830 G.f.: exp( Sum_{n&gt;=1} x^n/n * Sum_{k=0..n} binomial(n^2, n*k) * x^k ).
 * @author Gregory Morse
 */
public class A206830 extends FromLogDerivative {

  /** Construct the sequence. */
  public A206830() {
    super(new LambdaSequence(1, n -> Integers.SINGLETON.sum((n + 1) / 2, n, k -> Binomial.binomial((long) k * k, (long) k * (n - k)).multiply(n).divide(k))));
  }
}
