package irvine.oeis.a167;

import irvine.oeis.base.DyckPathRunTriangle;

/**
 * A167637 Triangle read by rows: T(n,k) is the number of Dyck paths of semilength n, having no ascents and no descents of length 1, and having k peaks at even level.
 * @author Gregory Morse
 */
public class A167637 extends DyckPathRunTriangle {

  /** Construct the sequence. */
  public A167637() {
    super(Mode.NO_UNIT_RUN, Statistic.EVEN_PEAKS, n -> n / 2);
  }
}
