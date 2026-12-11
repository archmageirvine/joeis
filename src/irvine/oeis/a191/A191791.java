package irvine.oeis.a191;

import irvine.oeis.base.DyckPathPattern.Mode;
import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A191791 Triangle read by rows: T(n,k) is the number of length n left factors of Dyck paths having k UDUD's, where U=(1,1) and D=(1,-1).
 * @author Gregory Morse
 */
public class A191791 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A191791() {
    super(0, "UDUD", 2, 2, -1, Mode.PREFIX);
  }
}
