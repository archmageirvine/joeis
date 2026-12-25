package irvine.oeis.a108;

import irvine.oeis.triangle.TernaryExcursionStatistics;

/**
 * A108451 Triangle read by rows: T(n,k) is number of paths from (0,0) to (3n,0) that stay in the first quadrant (but may touch the horizontal axis), consisting of steps u=(2,1),U=(1,2), or d=(1,-1) and have k pyramids of the first kind (a pyramid of the first kind is a sequence u^pd^p for some positive integer p, starting at the x-axis).
 * @author Gregory Morse
 */
public class A108451 extends TernaryExcursionStatistics {

  /** Construct the sequence. */
  public A108451() {
    super(0, Statistic.SMALL_PYRAMIDS);
  }
}
