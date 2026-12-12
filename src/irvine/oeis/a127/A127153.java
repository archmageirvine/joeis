package irvine.oeis.a127;

import irvine.oeis.base.DyckPathPattern.Mode;
import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A127153 Triangle read by rows: T(n,k) is the number of Dyck paths of semilength n and having k UDUD's starting at level 0; here U=(1,1), D=(1,-1) (0&lt;=k&lt;=n-1).
 * @author Gregory Morse
 */
public class A127153 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A127153() {
    super(0, "UDUD", 1, 1, 0, Mode.DYCK);
  }
}
