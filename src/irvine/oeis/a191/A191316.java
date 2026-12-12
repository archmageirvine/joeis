package irvine.oeis.a191;

import irvine.oeis.base.DyckPathPattern.Mode;
import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A191316 Triangle read by rows: T(n,k) is the number of dispersed Dyck paths of length n having k UDU's, where U = (1,1) and D = (1,-1).
 * @author Gregory Morse
 */
public class A191316 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A191316() {
    super(0, "UDU", 0, 2, 2, h -> true, Mode.DISPERSED);
  }
}
