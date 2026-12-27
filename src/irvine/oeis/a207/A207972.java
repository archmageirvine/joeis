package irvine.oeis.a207;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.FromLogDerivative;

/**
 * A207972 Expansion of g.f.: exp( Sum_{n&gt;=1} 5*Fibonacci(n^2) * x^n/n ).
 * @author Gregory Morse
 */
public class A207972 extends FromLogDerivative {

  /** Construct the sequence. */
  public A207972() {
    super(new LambdaSequence(1, n -> Functions.FIBONACCI.z((long) n * n).multiply(5)));
  }
}
