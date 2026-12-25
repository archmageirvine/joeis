package irvine.oeis.a109;

import irvine.oeis.triangle.TernaryExcursionStatistics;

/**
 * A109157 Triangle read by rows: T(n,k) is number of paths from (0,0) to (3n,0) that stay in the first quadrant (but may touch the horizontal axis), consisting of steps u=(2,1),U=(1,2), or d=(1,-1) and having sum of the heights of its pyramids equal to k (a pyramid is a sequence u^pd^p or U^pd^(2p) for some positive integer p, starting at the x-axis; p is the height of the pyramid).
 * @author Gregory Morse
 */
public class A109157 extends TernaryExcursionStatistics {

  /** Construct the sequence. */
  public A109157() {
    super(0, Statistic.PYRAMID_HEIGHT);
  }
}
