package irvine.oeis.a191;

import irvine.oeis.base.DyckPathPattern.Mode;
import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A191523 Triangle read by rows: T(n,k) is the number of left factors of Dyck paths of length n and having k double rises, i.e., two consecutive (1,1)-steps (n&gt;=1, 0&lt;=k&lt;=n-1).
 * @author Gregory Morse
 */
public class A191523 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A191523() {
    super(1, "UU", 1, 1, -1, Mode.PREFIX);
  }
}
