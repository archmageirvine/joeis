package irvine.oeis.a102;

import irvine.oeis.base.DyckPathRunTriangle;

/**
 * A102404 Triangle read by rows: T(n,k) is number of Dyck paths of semilength n having k ascents of length 1 starting at an even level.
 * @author Gregory Morse
 */
public class A102404 extends DyckPathRunTriangle {

  /** Construct the sequence. */
  public A102404() {
    super(Mode.DYCK, Statistic.EVEN_UNIT_ASCENTS, n -> n);
  }
}
