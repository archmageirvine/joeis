package irvine.oeis.a368;

import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A368504 Square array T(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where T(n,k) = Sum_{j=0..n} k^(n-j) * j^k.
 * @author Gregory Morse
 */
public class A368504 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A368504() {
    super(0, 0, 0, -1, (n, k) -> Rationals.SINGLETON.sum(0, n, j -> new Q(Z.valueOf(k)).pow(Z.valueOf(n).subtract(j).longValueExact()).multiply(Z.valueOf(j).pow(k))).toZ());
  }
}
