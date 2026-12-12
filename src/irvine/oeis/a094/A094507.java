package irvine.oeis.a094;

import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A094507 Triangle read by rows: T(n,k) is number of Dyck paths of semilength n and having k UDUD's (here U=(1,1), D=(1,-1)).
 * @author Gregory Morse
 */
public class A094507 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A094507() {
    super("UDUD", 1, 1);
  }
}
