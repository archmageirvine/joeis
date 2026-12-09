package irvine.oeis.a371;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A371100 Array A read by upward antidiagonals in which the entry A(n,k) in row n and column k is defined by A(n, k) = 4^n*(6*k - 3 - 2*(-1)^n) + (4^n - 1)/3, n,k &gt;= 1.
 * k) = 4^n*(6*k - 3 - 2*(-1)^n) + (4^n - 1)/3, n,k &gt;= 1.
 * @author Gregory Morse
 */
public class A371100 extends LambdaArray {

  /** Construct the sequence. */
  public A371100() {
    super(1, 1, 1, 1, (n, k) -> Z.valueOf(6L * k - ((n & 1) == 0 ? 5 : 1)).shiftLeft(2 * n)
      .add(Z.ONE.shiftLeft(2 * n).subtract(1).divide(3)));
  }
}
