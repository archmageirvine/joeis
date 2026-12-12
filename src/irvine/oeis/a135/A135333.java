package irvine.oeis.a135;

import irvine.oeis.base.DyckPathPattern.Mode;
import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A135333 Triangle read by rows: T(n,k) is the number of Dyck paths of semilength n having k DUDU's starting at level 1.
 * @author Gregory Morse
 */
public class A135333 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A135333() {
    super(0, "DUDU", 2, 1, 1, Mode.DYCK);
  }
}
