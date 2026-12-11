package irvine.oeis.a097;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A097887 Triangle read by rows: T(n,k) is the number of Motzkin paths of length n having k low humps. (A hump is an upstep followed by 0 or more flatsteps followed by a downstep. A low hump is a hump that starts at level zero.).
 * @author Gregory Morse
 */
public class A097887 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A097887() {
    super(0, Mode.MOTZKIN, Statistic.BASE_HUMP, 0, 0, n -> n / 2);
  }
}
