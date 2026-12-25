package irvine.oeis.a254;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A254131 Rectangular array A read by upward antidiagonals in which the entry in row n and column k is defined by A(n,k) = A254067(n,k) - A257499(n,k), n,k &gt;= 1.
 * @author Gregory Morse
 */
public class A254131 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A254131() {
    super(1, 1, 1, 1, (n, k) -> new Q(Z.valueOf(3).pow(n).subtract(Z.valueOf(2).pow(Z.valueOf(n).add(1))).multiply(Z.valueOf(6).multiply(k).subtract(3).add(Z.NEG_ONE.pow(n).multiply(2))).add(1), 6).toZ());
  }
}
