package irvine.oeis.a191;

import irvine.oeis.base.DyckPathPattern.Mode;
import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A191387 Triangle read by rows: T(n,k) is the number of dispersed Dyck paths of length n with k valleys at level 0.
 * @author Gregory Morse
 */
public class A191387 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A191387() {
    super(0, "DU", 0, 2, 2, h -> h == 1, Mode.DISPERSED);
  }
}
