package irvine.oeis.a121;

import irvine.oeis.base.NondecreasingDyckPathTriangle;

/**
 * A121529 Triangle read by rows: T(n,k) is the number of nondecreasing Dyck paths of semilength n and having k double rises at an odd level (n &gt;= 1, k &gt;= 0).
 * @author Gregory Morse
 */
public class A121529 extends NondecreasingDyckPathTriangle {

  /** Construct the sequence. */
  public A121529() {
    super(1, 1, Statistic.ODD_DOUBLE_RISES);
  }
}
