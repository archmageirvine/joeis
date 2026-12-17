package irvine.oeis.a241;

import irvine.oeis.BallotExtrema;

/**
 * A241780 Number of standard Young tableaux with n cells and exactly nine successions.
 * @author Gregory Morse
 */
public class A241780 extends BallotExtrema {

  /** Construct the sequence. */
  public A241780() {
    super(10, Statistic.FLATS, 9);
  }
}
