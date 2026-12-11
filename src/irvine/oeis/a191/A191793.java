package irvine.oeis.a191;

import irvine.oeis.base.DyckPathPattern.Mode;
import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A191793 Triangle read by rows: T(n,k) is the number of length n left factors of Dyck paths having k UUDD's, where U=(1,1) and D=(1,-1).
 * @author Gregory Morse
 */
public class A191793 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A191793() {
    super(0, "UUDD", 0, 4, -1, Mode.PREFIX);
  }
}
