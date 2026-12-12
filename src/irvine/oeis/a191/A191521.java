package irvine.oeis.a191;

import irvine.oeis.base.DyckPathPattern.Mode;
import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A191521 Triangle read by rows: T(n,k) is the number of left factors of Dyck paths of length n that have k valleys (i.e., a (1,-1)-step followed by a (1,1)-step).
 * @author Gregory Morse
 */
public class A191521 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A191521() {
    super(0, "DU", 1, 2, -1, Mode.PREFIX);
  }
}
