package irvine.oeis.a097;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A097611 Triangle read by rows: T(n,k) is number of Motzkin paths of length n having k peaks at height 1.
 * @author Gregory Morse
 */
public class A097611 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A097611() {
    super(0, Mode.MOTZKIN, Statistic.BASE_PEAK, 0, 0, n -> n / 2);
  }
}
