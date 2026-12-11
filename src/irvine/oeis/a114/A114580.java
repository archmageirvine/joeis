package irvine.oeis.a114;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A114580 Triangle read by rows: T(n,k) is the number of Motzkin paths of length n having k ascents (0&lt;=k&lt;=floor(n/2)); an ascent is a maximal string of upsteps.
 * @author Gregory Morse
 */
public class A114580 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A114580() {
    super(0, Mode.MOTZKIN, Statistic.ASCENT, 0, 0, n -> n / 2);
  }
}
