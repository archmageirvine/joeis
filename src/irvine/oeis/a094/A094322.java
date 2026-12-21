package irvine.oeis.a094;

import irvine.oeis.base.DyckPathRunTriangle;

/**
 * A094322 Triangle read by rows: T(n,k) is the number of Dyck paths of semilength n having k pyramids.
 * @author Gregory Morse
 */
public class A094322 extends DyckPathRunTriangle {

  /** Construct the sequence. */
  public A094322() {
    super(Mode.DYCK, Statistic.BASE_PYRAMIDS, n -> n);
  }
}
