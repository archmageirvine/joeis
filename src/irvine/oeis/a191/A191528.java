package irvine.oeis.a191;

import irvine.oeis.base.DyckPathPattern.Mode;
import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A191528 Triangle read by rows: T(n,k) is the number of left factors of Dyck paths of length n that have k returns to the axis.
 * @author Gregory Morse
 */
public class A191528 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A191528() {
    super(0, "D", 0, 2, 1, Mode.PREFIX);
  }
}
