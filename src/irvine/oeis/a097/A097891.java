package irvine.oeis.a097;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A097891 Triangle read by rows: T(n,k) is the number of Motzkin paths of length n and having k peaks at odd height.
 * @author Gregory Morse
 */
public class A097891 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A097891() {
    super(0, Mode.MOTZKIN, Statistic.ODD_PEAK, 0, 0, n -> n / 2);
  }
}
