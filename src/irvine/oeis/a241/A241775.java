package irvine.oeis.a241;

import irvine.oeis.BallotExtrema;

/**
 * A241775 Number of standard Young tableaux with n cells and exactly four successions.
 * @author Gregory Morse
 */
public class A241775 extends BallotExtrema {

  /** Construct the sequence. */
  public A241775() {
    super(5, Statistic.FLATS, 4);
  }
}
