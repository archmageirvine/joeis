package irvine.oeis.a191;

import irvine.oeis.base.DyckPathPattern.Mode;
import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A191792 Number of length n left factors of Dyck paths having no UDUD's; here U=(1,1) and D=(1,-1).
 * @author Gregory Morse
 */
public class A191792 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A191792() {
    super(0, "UDUD", 0, 0, -1, Mode.PREFIX);
  }
}
