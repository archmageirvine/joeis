package irvine.oeis.a374;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A374667 Triangle T(n,k) (1 &lt;= k &lt;= n) read by rows: T(n,k) = c_n * F(k)/F(k+2) where c_n = LCM of F(3), F(4), ... F(n+2) (and F() are the Fibonacci numbers).
 * @author Gregory Morse
 */
public class A374667 extends LambdaTriangle {

  /** Construct the sequence. */
  public A374667() {
    super(1, 1, 1, (n, k) -> {
      Z lcm = Z.ONE;
      for (int j = 1; j <= n; ++j) {
        lcm = lcm.lcm(Functions.FIBONACCI.z(j + 2));
      }
      return lcm.divide(Functions.FIBONACCI.z(k + 2)).multiply(Functions.FIBONACCI.z(k));
    });
  }
}
