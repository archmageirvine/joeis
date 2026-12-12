package irvine.oeis.a166;

import irvine.oeis.base.DyckPathRunTriangle;

/**
 * A166299 Triangle read by rows: T(n,k) is the number of Dyck paths of semilength n, having no ascents and no descents of length 1, and having k UUDD's starting at level 0.
 * @author Gregory Morse
 */
public class A166299 extends DyckPathRunTriangle {

  /** Construct the sequence. */
  public A166299() {
    super(Mode.NO_UNIT_RUN, Statistic.BASE_DOUBLE_PEAKS, n -> n / 2);
  }
}
