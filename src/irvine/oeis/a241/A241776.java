package irvine.oeis.a241;

import irvine.oeis.BallotExtrema;

/**
 * A241776 Number of standard Young tableaux with n cells and exactly five successions.
 * @author Gregory Morse
 */
public class A241776 extends BallotExtrema {

  /** Construct the sequence. */
  public A241776() {
    super(6, Statistic.FLATS, 5);
  }
}
