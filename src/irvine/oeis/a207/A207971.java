package irvine.oeis.a207;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.FromLogDerivative;

/**
 * A207971 G.f.: exp( Sum_{n&gt;=1} 5*Fibonacci(n)^(2*n) * x^n/n ).
 * @author Gregory Morse
 */
public class A207971 extends FromLogDerivative {

  /** Construct the sequence. */
  public A207971() {
    super(new LambdaSequence(1, n -> Functions.FIBONACCI.z(n).pow(2 * n).multiply(5)));
  }
}
