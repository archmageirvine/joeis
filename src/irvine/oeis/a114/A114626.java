package irvine.oeis.a114;

import irvine.oeis.base.DyckPathPattern.Mode;
import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A114626 Triangle read by rows: T(n,k) is the number of hill-free Dyck paths of semilength n and having k peaks at level 2; 0&lt;= k&lt;=n-1, n&gt;=2 (a Dyck path is said to be hill-free if it has no peaks at level 1).
 * @author Gregory Morse
 */
public class A114626 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A114626() {
    super(2, "UD", 0, 1, 1, h -> h == 1, Mode.HILL_FREE);
  }
}
