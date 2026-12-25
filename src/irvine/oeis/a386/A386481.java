package irvine.oeis.a386;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A386481 Array read by upward antidiagonals: T(k,n) = 1 (k = 0, n &gt;= 0), T(k,n) = binomial(n,2)*k^2 + n*(k-1) + 1 (k &gt;= 1, n &gt;= 0).
 * @author Gregory Morse
 */
public class A386481 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A386481() {
    super(0, 0, 0, 1, (k, n) -> Z.valueOf(k).equals(Z.ZERO) ? Z.ONE : Functions.BINOMIAL.z(Z.valueOf(n), Z.TWO).multiply(Z.valueOf(k).pow(2)).add(Z.valueOf(k).subtract(1).multiply(n)).add(1));
  }
}
