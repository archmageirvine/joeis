package irvine.oeis.a135;

import irvine.oeis.base.DyckPathPattern.Mode;
import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A135329 Triangle read by rows: T(n,k) is the number of Dyck paths of semilength n having k DDUU's starting at level 2.
 * @author Gregory Morse
 */
public class A135329 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A135329() {
    super(0, "DDUU", 2, 2, 2, Mode.DYCK);
  }
}
