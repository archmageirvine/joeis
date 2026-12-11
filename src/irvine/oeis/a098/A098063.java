package irvine.oeis.a098;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A098063 Triangle read by rows: T(n,k) = number of peakless Motzkin paths of length n and having k level steps at height &gt;0 (can be easily expressed using RNA secondary structure terminology).
 * @author Gregory Morse
 */
public class A098063 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A098063() {
    super(0, Mode.PEAKLESS, Statistic.HIGH_FLAT, 0, 0, null);
  }
}
