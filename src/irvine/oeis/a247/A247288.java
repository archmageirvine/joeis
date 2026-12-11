package irvine.oeis.a247;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A247288 Triangle read by rows: T(n,k) is the number of peakless Motzkin paths of length n having k weak peaks.
 * @author Gregory Morse
 */
public class A247288 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A247288() {
    super(0, Mode.PEAKLESS, Statistic.WEAK_PEAK, 0, 0, n -> Math.max(0, n - 1));
  }
}
