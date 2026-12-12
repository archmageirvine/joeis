package irvine.oeis.a135;

import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A135306 Triangle read by rows: T(n,k) = the number of Dyck paths of semilength n with k UDDU's.
 * @author Gregory Morse
 */
public class A135306 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A135306() {
    super("UDDU", 1, 2);
  }
}
