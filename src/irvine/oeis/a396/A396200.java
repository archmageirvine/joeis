package irvine.oeis.a396;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A396200 Triangle read by rows: T(n, k) = Sum_{i=0..n} binomial(2*i, i) * binomial(n - 2*i, k - i).
 * @author Gregory Morse
 */
public class A396200 extends LambdaTriangle {

  /** Construct the sequence. */
  public A396200() {
    super(0, (n, k) -> Integers.SINGLETON.sum(0, Math.max(k, n - k), i -> Binomial.binomial(n + 1L, i)));
  }
}
