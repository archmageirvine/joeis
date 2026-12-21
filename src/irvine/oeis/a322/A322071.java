package irvine.oeis.a322;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A322071 Triangle read by rows: T(n, k) is the largest integer m such that m*k^k &lt;= 2*n^k.
 * @author Gregory Morse
 */
public class A322071 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A322071() {
    super(1, 1, 1, (n, k) -> new Q(Z.valueOf(n).pow(k).multiply(2), Z.valueOf(k).pow(k)).floor());
  }
}
