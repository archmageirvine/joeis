package irvine.oeis.a326;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A326832 Triangle read by rows: T(n, k) = (-1)^(n - k) * binomial(2n + 1, n - k) * L(2k + 1), 0 &lt;= k &lt;= n, where L(k) is the k-th Lucas number (A000032).
 * @author Gregory Morse
 */
public class A326832 extends LambdaTriangle {

  /** Construct the sequence. */
  public A326832() {
    super(0, (n, k) -> Functions.BINOMIAL.z(2L * n + 1, n - k).multiply(Functions.LUCAS.z(2L * k + 1))
      .multiply(((n - k) & 1) == 0 ? 1 : -1));
  }
}
