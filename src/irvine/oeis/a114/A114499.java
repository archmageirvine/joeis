package irvine.oeis.a114;

import irvine.oeis.base.DyckPathPattern.Mode;
import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A114499 Triangle read by rows: number of Dyck paths of semilength n having k 3-bridges of a given shape (0&lt;=k&lt;=floor(n/3)). A 3-bridge is a subpath of the form UUUDDD or UUDUDD starting at level 0.
 * @author Gregory Morse
 */
public class A114499 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A114499() {
    super(0, "UUUDDD", 0, 3, 0, Mode.DYCK);
  }
}
