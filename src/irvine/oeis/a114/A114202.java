package irvine.oeis.a114;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A114202 A Pascal-Jacobsthal triangle.
 * @author Gregory Morse
 */
public class A114202 extends LambdaTriangle {

  /** Construct the sequence. */
  public A114202() {
    super(0, (n, k) -> Integers.SINGLETON.sum(0, Math.min(k, n - k), i -> Binomial.binomial(n - k, i)
      .multiply(Binomial.binomial(k, i)).multiply(Functions.JACOBSTHAL.z(i + 1))));
  }
}
