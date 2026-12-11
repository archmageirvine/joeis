package irvine.oeis.a089;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A089738 Triangle of T(n,k)=number of peakless Motzkin paths of length n containing k valleys (can be easily expressed using RNA secondary structure terminology).
 * @author Gregory Morse
 */
public class A089738 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A089738() {
    super(0, Mode.PEAKLESS, Statistic.VALLEY, 0, 0, n -> Math.max(0, n / 3 - 1));
  }
}
