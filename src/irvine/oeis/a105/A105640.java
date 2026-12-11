package irvine.oeis.a105;

import irvine.oeis.base.DyckPathPattern.Mode;
import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A105640 Triangle read by rows: T(n,k) is the number of hill-free Dyck paths of semilength n and having k UUDD's, where U=(1,1) and D=(1,-1) (0&lt;=k&lt;=floor(n/2), n&gt;=2). A hill in a Dyck path is a peak at level 1.
 * @author Gregory Morse
 */
public class A105640 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A105640() {
    super(2, "UUDD", 0, 0, 2, h -> true, Mode.HILL_FREE);
  }
}
