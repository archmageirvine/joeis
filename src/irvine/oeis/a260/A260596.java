package irvine.oeis.a260;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A260596 Array A read by upward antidiagonals in which the entry A(n,k) in row n and column k is defined by A(n,k) = (8 + (3*floor((4*n + 1)/3) - 2)*4^k)/12, n,k &gt;= 1.
 * @author Gregory Morse
 */
public class A260596 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A260596() {
    super(1, 1, 1, 1, (n, k) -> new Q(new Q(Z.valueOf(4).multiply(n).add(1), 3).floor().multiply(3).subtract(2).multiply(Z.valueOf(4).pow(k)).add(8), 12).toZ());
  }
}
