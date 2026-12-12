package irvine.oeis.a135;

import irvine.oeis.base.DyckPathPattern.Mode;
import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A135328 Triangle read by rows: T(n,k) is the number of Dyck paths of semilength n having k UDDU's starting at level 1.
 * @author Gregory Morse
 */
public class A135328 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A135328() {
    super(0, "UDDU", 1, 2, 1, Mode.DYCK);
  }
}
