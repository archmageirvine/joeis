package irvine.oeis.a135;

import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A135308 Triangle read by rows: T(n,k) = the number of Dyck paths of semilength n with k DUUU's.
 * @author Gregory Morse
 */
public class A135308 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A135308() {
    super("DUUU", 1, 3);
  }
}
