package irvine.oeis.a318;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A318405 Rectangular array R read by antidiagonals: R(n,k) = F(n+1)^k - k*F(n-1)*F(n)^(k-1), where F(n) = A000045(n), the n-th Fibonacci number; n &gt;= 0, k &gt;= 1.
 * @author Gregory Morse
 */
public class A318405 extends LambdaArray {

  /** Construct the sequence. */
  public A318405() {
    super(0, (n, k) -> Functions.FIBONACCI.z(n + 1).pow(k + 1)
      .subtract(Functions.FIBONACCI.z(n).pow(k).multiply(n == 0 ? Z.ONE : Functions.FIBONACCI.z(n - 1)).multiply(k + 1)));
  }
}
