package irvine.oeis.a091;

import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A091894 Triangle read by rows: T(n,k) is the number of Dyck paths of semilength n, having k ddu's [here u = (1,1) and d = (1,-1)].
 * @author Gregory Morse
 */
public class A091894 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A091894() {
    super("DDU", 1, 2);
  }
}
