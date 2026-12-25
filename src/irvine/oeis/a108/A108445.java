package irvine.oeis.a108;

import irvine.oeis.triangle.TernaryExcursionStatistics;

/**
 * A108445 Triangle read by rows: T(n,k) is number of paths from (0,0) to (3n,0) that stay in the first quadrant (but may touch the horizontal axis), consisting of steps u=(2,1),U=(1,2), or d=(1,-1) and have k pyramids (a pyramid is a sequence u^pd^p or U^pd^(2p) for some positive integer p, starting at the x-axis).
 * @author Gregory Morse
 */
public class A108445 extends TernaryExcursionStatistics {

  /** Construct the sequence. */
  public A108445() {
    super(0, Statistic.PYRAMIDS);
  }
}
