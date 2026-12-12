package irvine.oeis.a114;

import irvine.oeis.base.DyckPathRunTriangle;

/**
 * A114516 Triangle read by rows: T(n,k) is number of Dyck paths of semilength n in which the number of ascents and descents of length 1 is equal to k (0&lt;=k&lt;=2n).
 * @author Gregory Morse
 */
public class A114516 extends DyckPathRunTriangle {

  /** Construct the sequence. */
  public A114516() {
    super(Mode.DYCK, Statistic.UNIT_RUNS, n -> 2 * n);
  }
}
