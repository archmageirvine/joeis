package irvine.oeis.a102;

import irvine.oeis.base.DyckPathRunTriangle;

/**
 * A102405 Triangle read by rows: T(n,k) is number of Dyck paths of semilength n having k ascents of length 1 that start at an odd level.
 * @author Gregory Morse
 */
public class A102405 extends DyckPathRunTriangle {

  /** Construct the sequence. */
  public A102405() {
    super(Mode.DYCK, Statistic.ODD_UNIT_ASCENTS, n -> n - 2);
  }
}
