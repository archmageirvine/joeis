package irvine.oeis.a191;

import irvine.oeis.base.DyckPathPattern.Mode;
import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A191310 Triangle read by rows: T(n,k) is the number of dispersed Dyck paths (i.e., Motzkin paths with no (1,0) steps at positive heights) of length n having k up-steps starting at level 0.
 * @author Gregory Morse
 */
public class A191310 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A191310() {
    super(0, "U", 0, 0, 2, h -> h == 0, Mode.DISPERSED);
  }
}
