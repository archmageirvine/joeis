package irvine.oeis.a247;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A247286 Triangle read by rows: T(n,k) is the number of Motzkin paths of length n having k weak peaks.
 * @author Gregory Morse
 */
public class A247286 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A247286() {
    super(0, Mode.MOTZKIN, Statistic.WEAK_PEAK, 0, 0, n -> Math.max(0, n - 1));
  }
}
