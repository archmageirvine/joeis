package irvine.oeis.a098;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A098076 Triangle read by rows: T(n,k) is the number of peakless Motzkin paths of length n and height k (can be easily expressed using RNA secondary structure terminology).
 * @author Gregory Morse
 */
public class A098076 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A098076() {
    super(0, Mode.PEAKLESS, Statistic.MAX_HEIGHT, 0, 0, n -> Math.max(0, (n - 1) / 2));
  }
}
