package irvine.oeis.a114;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A114712 Triangle read by rows: T(n,k) = number of peakless Motzkin paths of length n and having k ascents (0&lt;=k&lt;=floor(n/3)).
 * @author Gregory Morse
 */
public class A114712 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A114712() {
    super(0, Mode.PEAKLESS, Statistic.ASCENT, 0, 0, n -> n / 3);
  }
}
