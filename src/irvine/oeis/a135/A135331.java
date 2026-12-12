package irvine.oeis.a135;

import irvine.oeis.base.DyckPathPattern.Mode;
import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A135331 Triangle read by rows: T(n,k) is the number of Dyck paths of semilength n having k DUUU's starting at level 1.
 * @author Gregory Morse
 */
public class A135331 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A135331() {
    super(0, "DUUU", 1, 3, 1, Mode.DYCK);
  }
}
