package irvine.oeis.a158;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.FromLogDerivative;

/**
 * A158097 G.f.: A(x) = exp( Sum_{n&gt;=1} x^n/n * 2^(n^2)/(1 - 2^(n^2)*x^n) ).
 * @author Gregory Morse
 */
public class A158097 extends FromLogDerivative {

  /** Construct the sequence. */
  public A158097() {
    super(new LambdaSequence(1, n -> Integers.SINGLETON.sumdiv(n, d -> Z.valueOf(n / d).shiftLeft((long) d * n))));
  }
}
