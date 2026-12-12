package irvine.oeis.a114;

import irvine.oeis.base.DyckPathPattern.Mode;
import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A114588 Triangle read by rows: T(n,k) is the number of hill-free Dyck paths of semilength n and having k peaks at even levels (0&lt;=k&lt;=n-1; n&gt;=1). A hill in a Dyck path is a peak at level 1.
 * @author Gregory Morse
 */
public class A114588 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A114588() {
    super(1, "UD", 0, 1, 1, h -> (h & 1) == 1, Mode.HILL_FREE);
  }
}
