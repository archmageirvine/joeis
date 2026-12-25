package irvine.oeis.a257;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A257852 Array A read by upward antidiagonals in which the entry A(n,k) in row n and column k is defined by A(n,k) = (2^n*(6*k - 3 - 2*(-1)^n) - 1)/3, n,k &gt;= 1.
 * @author Gregory Morse
 */
public class A257852 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A257852() {
    super(1, 1, 1, 1, (n, k) -> new Q(Z.ONE.shiftLeft(n).multiply(Z.valueOf(6).multiply(k).subtract(3).subtract(Z.NEG_ONE.pow(n).multiply(2))).subtract(1), 3).toZ());
  }
}
