package irvine.oeis.a097;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A097885 Triangle read by rows: T(n,k) is the number of Motzkin paths of length n with k valleys (n&gt;=0, 0&lt;=k&lt;=floor(n/2)-1; a valley is a downstep followed by an upstep).
 * @author Gregory Morse
 */
public class A097885 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A097885() {
    super(0, Mode.MOTZKIN, Statistic.VALLEY, 0, 0, n -> Math.max(0, n / 2 - 1));
  }
}
