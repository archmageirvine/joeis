package irvine.oeis.a167;

import irvine.oeis.base.DyckPathRunTriangle;

/**
 * A167634 Triangle read by rows: T(n,k) is the number of Dyck paths of semilength n, having no ascents and no descents of length 1, and having k peaks at odd level.
 * @author Gregory Morse
 */
public class A167634 extends DyckPathRunTriangle {

  /** Construct the sequence. */
  public A167634() {
    super(Mode.NO_UNIT_RUN, Statistic.ODD_PEAKS, n -> (n - 1) / 2);
  }
}
