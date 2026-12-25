package irvine.oeis.a109;

import irvine.oeis.triangle.TernaryExcursionStatistics;

/**
 * A109158 Triangle read by rows: T(n,k) is number of paths from (0,0) to (3n,0) that stay in the first quadrant (but may touch the horizontal axis), consisting of steps u=(2,1),U=(1,2), or d=(1,-1) and having height of last peak equal to k.
 * @author Gregory Morse
 */
public class A109158 extends TernaryExcursionStatistics {

  /** Construct the sequence. */
  public A109158() {
    super(1, Statistic.LAST_HEIGHT);
  }
}
