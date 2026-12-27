package irvine.oeis.a326;

import irvine.math.function.Functions;
import irvine.oeis.transform.SingleTransformSequence;

/**
 * A326197 Number of divisors of n that are not reachable from n with any combination of transitions x -&gt; gcd(x,sigma(x)) and x -&gt; gcd(x,phi(x)).
 * @author Gregory Morse
 */
public class A326197 extends SingleTransformSequence {

  /** Construct the sequence. */
  public A326197() {
    super(1, (t, n) -> Functions.SIGMA0.z(n).subtract(t), "", new A326196());
  }
}
