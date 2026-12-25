package irvine.oeis.a384;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A384216 Square array A(n,k), n &gt;= 0, k &gt;= 1, read by antidiagonals: A(n,k) = n! * [x^n] (1 + k*x)^(n/k).
 * @author Gregory Morse
 */
public class A384216 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A384216() {
    super(0, 0, 1, -1, (n, k) -> Integers.SINGLETON.product(0, Z.valueOf(n).subtract(1).longValueExact(), j -> Z.valueOf(n).subtract(Z.valueOf(k).multiply(j))));
  }
}
