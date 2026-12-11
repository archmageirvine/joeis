package irvine.oeis.a135;

import irvine.oeis.base.DyckPathPattern.Mode;
import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A135330 Triangle read by rows: T(n,k) is the number of Dyck paths of semilength n having k UUDU's starting at level 0.
 * @author Gregory Morse
 */
public class A135330 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A135330() {
    super(0, "UUDU", 0, 3, 0, Mode.DYCK);
  }
}
