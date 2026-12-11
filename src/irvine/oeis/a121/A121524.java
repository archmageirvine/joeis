package irvine.oeis.a121;

import irvine.oeis.base.NondecreasingDyckPathTriangle;

/**
 * A121524 Triangle read by rows: T(n,k) is the number of nondecreasing Dyck paths of semilength n and having k up steps starting at an odd level (0 &lt;= k &lt;= n-1).
 * @author Gregory Morse
 */
public class A121524 extends NondecreasingDyckPathTriangle {

  /** Construct the sequence. */
  public A121524() {
    super(1, 1, Statistic.ODD_UPS);
  }
}
