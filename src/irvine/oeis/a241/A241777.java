package irvine.oeis.a241;

import irvine.oeis.BallotExtrema;

/**
 * A241777 Number of standard Young tableaux with n cells and exactly six successions.
 * @author Gregory Morse
 */
public class A241777 extends BallotExtrema {

  /** Construct the sequence. */
  public A241777() {
    super(7, Statistic.FLATS, 6);
  }
}
