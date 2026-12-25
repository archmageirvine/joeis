package irvine.oeis.a108;

import irvine.oeis.triangle.TernaryExcursionStatistics;

/**
 * A108439 Triangle read by rows: T(n,k) is number of paths from (0,0) to (3n,0) that stay in the first quadrant (but may touch the horizontal axis), consisting of steps u=(2,1), U=(1,2), or d=(1,-1) and having abscissa of first return equal to 3k.
 * @author Gregory Morse
 */
public class A108439 extends TernaryExcursionStatistics {

  /** Construct the sequence. */
  public A108439() {
    super(1, Statistic.FIRST_RETURN);
  }
}
