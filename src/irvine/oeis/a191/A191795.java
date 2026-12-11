package irvine.oeis.a191;

import irvine.oeis.base.DyckPathPattern.Mode;
import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A191795 Triangle read by rows: T(n,k) is the number of length n left factors of Dyck paths having k DUU's, where U=(1,1) and D=(1,-1).
 * @author Gregory Morse
 */
public class A191795 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A191795() {
    super(0, "DUU", 1, 3, -1, Mode.PREFIX);
  }
}
