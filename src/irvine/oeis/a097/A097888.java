package irvine.oeis.a097;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A097888 Triangle read by rows: T(n,k) is the number of Motzkin paths of length n having k high humps. (A hump is an upstep followed by 0 or more flatsteps followed by a downstep. A high hump is a hump that starts at a level higher than zero.).
 * @author Gregory Morse
 */
public class A097888 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A097888() {
    super(0, Mode.MOTZKIN, Statistic.HIGH_HUMP, 0, 0, n -> Math.max(0, n / 2 - 1));
  }
}
