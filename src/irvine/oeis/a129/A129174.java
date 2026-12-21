package irvine.oeis.a129;

import irvine.oeis.base.WeightedDyckPathTriangle;

/**
 * A129174 Triangle read by rows: T(n,k) is the number of Dyck paths of semilength n such that the sum of the peak-abscissae is k (0 &lt;= k &lt;= n^2).
 * @author Gregory Morse
 */
public class A129174 extends WeightedDyckPathTriangle {

  /** Construct the sequence. */
  public A129174() {
    super(0, 0, 1, n -> n * n, (x, y, r, s) -> r > 0 && s < 0 ? x : 0);
  }
}
