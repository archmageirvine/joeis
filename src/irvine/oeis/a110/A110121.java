package irvine.oeis.a110;

import irvine.oeis.triangle.DelannoyPathStatisticTriangle;

/**
 * A110121 Triangle read by rows: T(n,k) (0 &lt;= k &lt;= floor(n/2)) is the number of Delannoy paths of length n, having k EE's crossing the line y = x (i.e., two consecutive E steps from the line y = x+1 to the line y = x-1).
 * @author Gregory Morse
 */
public class A110121 extends DelannoyPathStatisticTriangle {

  /** Construct the sequence. */
  public A110121() {
    super(Statistic.EAST_CROSSING, n -> n / 2 + 1);
  }
}
