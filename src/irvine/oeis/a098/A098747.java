package irvine.oeis.a098;

import irvine.oeis.base.DyckPathPattern.Mode;
import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A098747 Triangle read by rows: T(n,k) is the number of Dyck paths of semilength n having exactly k UDU's at low level.
 * @author Gregory Morse
 */
public class A098747 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A098747() {
    super(1, "UDU", 1, 1, 0, Mode.DYCK);
  }
}
