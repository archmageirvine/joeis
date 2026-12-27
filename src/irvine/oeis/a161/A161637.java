package irvine.oeis.a161;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.FromLogDerivative;

/**
 * A161637 G.f.: A(x) = exp( Sum_{n&gt;=1} x^n/(1 - 2^(n^2)*x^n)/n ).
 * @author Gregory Morse
 */
public class A161637 extends FromLogDerivative {

  /** Construct the sequence. */
  public A161637() {
    super(new LambdaSequence(1, n -> Integers.SINGLETON.sumdiv(n, d -> Z.valueOf(n / d).shiftLeft((long) d * (n - d)))));
  }
}
