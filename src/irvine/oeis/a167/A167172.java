package irvine.oeis.a167;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A167172 Triangle T(n,k) read by rows: T(n,k) = binomial(n, k) + A140356(n, k) - 1.
 * @author Gregory Morse
 */
public class A167172 extends LambdaTriangle {

  /** Construct the sequence. */
  public A167172() {
    super(0, (n, k) -> Binomial.binomial(n, k).add(Functions.FACTORIAL.z(Math.min(k, n - k))).subtract(1));
  }
}
