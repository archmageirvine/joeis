package irvine.oeis.a114;

import irvine.oeis.base.DyckPathPattern.Mode;
import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A114489 Triangle read by rows: T(n,k) is the number of Dyck paths of semilength n that have k valleys at level 1.
 * @author Gregory Morse
 */
public class A114489 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A114489() {
    super(0, "DU", 2, 1, 2, Mode.DYCK);
  }
}
