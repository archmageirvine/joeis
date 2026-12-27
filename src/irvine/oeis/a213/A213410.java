package irvine.oeis.a213;

import irvine.math.z.Binomial;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.FromLogDerivative;

/**
 * A213410 G.f.: exp( Sum_{n&gt;=1} binomial(3*n,n)^n/3^n * x^n/n ).
 * @author Gregory Morse
 */
public class A213410 extends FromLogDerivative {

  /** Construct the sequence. */
  public A213410() {
    super(new LambdaSequence(1, n -> Binomial.binomial(3 * n, n).divide(3).pow(n)));
  }
}
