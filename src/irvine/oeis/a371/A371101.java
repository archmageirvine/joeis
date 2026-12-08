package irvine.oeis.a371;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A371101 Array A read by upward antidiagonals in which the entry A(n,k) = A371092(A371100(n, k)), n,k &gt;= 1.
 * @author Gregory Morse
 */
public class A371101 extends LambdaArray {

  /** Construct the sequence. */
  public A371101() {
    super(1, 1, 1, 1, (n, k) -> CollatzBinaryExpansion.reduce(Z.valueOf(6L * k - ((n & 1) == 0 ? 5 : 1))).add(5).divide(6));
  }
}
