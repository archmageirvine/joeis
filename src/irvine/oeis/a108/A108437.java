package irvine.oeis.a108;

import irvine.oeis.triangle.TernaryExcursionStatistics;

/**
 * A108437 Triangle read by rows: T(n,k) is number of paths from (0,0) to (3n,0) that stay in the first quadrant (but may touch the horizontal axis), consisting of steps u=(2,1), U=(1,2), or d=(1,-1) and having height of the first peak equal to k.
 * @author Gregory Morse
 */
public class A108437 extends TernaryExcursionStatistics {

  /** Construct the sequence. */
  public A108437() {
    super(1, Statistic.FIRST_HEIGHT);
  }
}
