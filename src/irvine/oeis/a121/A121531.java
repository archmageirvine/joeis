package irvine.oeis.a121;

import irvine.oeis.base.NondecreasingDyckPathTriangle;

/**
 * A121531 Triangle read by rows: T(n,k) is the number of nondecreasing Dyck paths of semilength n and having k double rises at an even level (n &gt;= 1, k &gt;= 0). A nondecreasing Dyck path is a Dyck path for which the sequence of the altitudes of the valleys is nondecreasing.
 * @author Gregory Morse
 */
public class A121531 extends NondecreasingDyckPathTriangle {

  /** Construct the sequence. */
  public A121531() {
    super(1, 1, Statistic.EVEN_DOUBLE_RISES);
  }
}
