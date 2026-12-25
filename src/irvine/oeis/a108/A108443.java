package irvine.oeis.a108;

import irvine.oeis.triangle.TernaryExcursionStatistics;

/**
 * A108443 Triangle read by rows: T(n,k) is number of paths from (0,0) to (3n,0) that stay in the first quadrant (but may touch the horizontal axis), consisting of steps u=(2,1), U=(1,2), or d=(1,-1) and have k triple descents (i.e., ddd's).
 * @author Gregory Morse
 */
public class A108443 extends TernaryExcursionStatistics {

  /** Construct the sequence. */
  public A108443() {
    super(0, Statistic.TRIPLE_DESCENTS);
  }
}
