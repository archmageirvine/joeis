package irvine.oeis.a166;

import irvine.oeis.base.DyckPathRunTriangle;

/**
 * A166301 Triangle read by rows: T(n,k) is the number of Dyck paths of semilength n, having no ascents and no descents of length 1, and having pyramid weight k.
 * @author Gregory Morse
 */
public class A166301 extends DyckPathRunTriangle {

  /** Construct the sequence. */
  public A166301() {
    super(Mode.NO_UNIT_RUN, Statistic.PYRAMID_WEIGHT, n -> n);
  }
}
