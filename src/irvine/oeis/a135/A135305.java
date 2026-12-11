package irvine.oeis.a135;

import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A135305 Triangle read by rows: T(n,k) = the number of Dyck paths of semilength n with k UUUU's.
 * @author Gregory Morse
 */
public class A135305 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A135305() {
    super("UUUU", 3, 1);
  }
}
