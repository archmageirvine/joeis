package irvine.oeis.a200;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.FromLogDerivative;

/**
 * A200002 G.f.: exp( Sum_{n&gt;=1} C(2*n,n)^n/2^n * x^n/n ).
 * @author Gregory Morse
 */
public class A200002 extends FromLogDerivative {

  /** Construct the sequence. */
  public A200002() {
    super(new LambdaSequence(1, n -> Functions.BINOMIAL.z(2 * n, n).divide2().pow(n)));
  }
}
