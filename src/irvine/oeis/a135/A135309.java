package irvine.oeis.a135;

import irvine.oeis.base.DyckPathPattern.Mode;
import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A135309 Triangle read by rows: T(n,k) is the number of Dyck paths of semilength n having k UUUU's starting at level 0.
 * @author Gregory Morse
 */
public class A135309 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A135309() {
    super(0, "UUUU", 0, 4, 0, Mode.DYCK);
  }
}
