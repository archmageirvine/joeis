package irvine.oeis.a108;

import irvine.oeis.triangle.TernaryExcursionStatistics;

/**
 * A108428 Triangle read by rows: T(n,k) is number of paths from (0,0) to (3n,0) that stay in the first quadrant (but may touch the horizontal axis), consisting of steps u=(2,1),U=(1,2), or d=(1,-1) and have k doubledescents (i.e., dd's).
 * @author Gregory Morse
 */
public class A108428 extends TernaryExcursionStatistics {

  /** Construct the sequence. */
  public A108428() {
    super(0, Statistic.DOUBLE_DESCENTS);
  }
}
