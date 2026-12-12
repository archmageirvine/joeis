package irvine.oeis.a092;

import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A092107 Triangle read by rows: T(n,k) is the number of Dyck paths of semilength n having exactly k UUU's (triple rises) where U=(1,1). Rows have 1,1,1,2,3,4,5,... entries, respectively.
 * @author Gregory Morse
 */
public class A092107 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A092107() {
    super("UUU", 2, 1);
  }
}
