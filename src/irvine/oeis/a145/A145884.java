package irvine.oeis.a145;

import irvine.oeis.base.WeightedDyckPathTriangle;

/**
 * A145884 Triangle read by rows: T(n,k) is the number of Dyck paths of semilength n such that the difference between the sum of the valley abscissae and number of valleys is k (0 &lt;= k &lt;= (n-1)^2).
 * @author Gregory Morse
 */
public class A145884 extends WeightedDyckPathTriangle {

  /** Construct the sequence. */
  public A145884() {
    super(0, 0, 1, n -> n == 0 ? 0 : (n - 1) * (n - 1), (x, y, r, s) -> r < 0 && s > 0 ? x - 1 : 0);
  }
}
