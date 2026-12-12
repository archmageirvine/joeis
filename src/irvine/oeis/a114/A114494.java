package irvine.oeis.a114;

import irvine.oeis.base.DyckPathPattern.Mode;
import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A114494 Triangle read by rows: T(n,k) is number of hill-free Dyck paths of semilength n and having k returns to the x-axis. (A Dyck path is said to be hill-free if it has no peaks at level 1.).
 * @author Gregory Morse
 */
public class A114494 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A114494() {
    super(1, "D", 1, 0, 2, h -> h == 1, Mode.HILL_FREE);
  }
}
