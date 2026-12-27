package irvine.oeis.a163;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.FromLogDerivative;

/**
 * A163572 G.f.: A(x) = exp( Sum_{n&gt;=1} (1 + 2*A006519(n)*x)^n * x^n/n ) where A006519(n) is the highest power of 2 dividing n.
 * @author Gregory Morse
 */
public class A163572 extends FromLogDerivative {

  /** Construct the sequence. */
  public A163572() {
    super(new LambdaSequence(1, n -> Integers.SINGLETON.sum((n + 1) / 2, n, k -> Binomial.binomial(k, n - k).multiply(n).divide(k).shiftLeft((long) (n - k) * (1 + Long.numberOfTrailingZeros(k))))));
  }
}
