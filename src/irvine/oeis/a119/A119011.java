package irvine.oeis.a119;

import irvine.oeis.base.DyckPathPattern.Mode;
import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A119011 Triangle read by rows: T(n,k) is the number of hill-free Dyck paths of semilength n and having k valleys strictly above the x-axis (0&lt;=k&lt;=n-2; n&gt;=2). A hill in a Dyck path is a peak at level 1.
 * @author Gregory Morse
 */
public class A119011 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A119011() {
    super(2, "DU", 0, 2, 1, h -> h >= 2, Mode.HILL_FREE);
  }
}
