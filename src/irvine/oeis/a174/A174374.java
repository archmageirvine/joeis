package irvine.oeis.a174;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A174374 Derivative Pascal's triangle (version 2) read by rows: smallest prime(n)&gt;C(m,k)=binomial(m,k)=m!/(k!*(m-k)!), 0&lt;=k&lt;=m.
 * @author Gregory Morse
 */
public class A174374 extends LambdaTriangle {

  /** Construct the sequence. */
  public A174374() {
    super(1, 0, 0, (n, k) -> Functions.PRIME_PI.z(Binomial.binomial(n, k)).add(1));
  }
}
