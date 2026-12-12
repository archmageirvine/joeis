package irvine.oeis.a191;

import irvine.oeis.base.DyckPathPattern.Mode;
import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A191525 Triangle read by rows: T(n,k) is the number of left factors of Dyck paths of length n and having k hills; a hill is a (1,1)-step starting at level 0 and followed by a (1,-1)-step.
 * @author Gregory Morse
 */
public class A191525 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A191525() {
    super(0, "UD", 0, 2, 0, Mode.PREFIX);
  }
}
