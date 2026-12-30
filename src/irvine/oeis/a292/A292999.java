package irvine.oeis.a292;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A292999 Triangle read by rows: T(n,k) (n &gt;= 1, 4 &lt;= k &lt;= n+3) is the number of k-sequences of balls colored with at most n colors such that exactly four balls are the same color as some other ball in the sequence.
 * @author Gregory Morse
 */
public class A292999 extends LambdaTriangle {

  /** Construct the sequence. */
  public A292999() {
    super(1, 1, 4, (n, k) -> Binomial.binomial(k, 4).multiply(Functions.FALLING_FACTORIAL.z(n, k - 3))
      .multiply(3L * (n + 3 - k) + 1));
  }
}
