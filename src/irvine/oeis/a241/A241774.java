package irvine.oeis.a241;

import irvine.oeis.BallotExtrema;

/**
 * A241774 Number of standard Young tableaux with n cells and exactly three successions.
 * @author Gregory Morse
 */
public class A241774 extends BallotExtrema {

  /** Construct the sequence. */
  public A241774() {
    super(4, Statistic.FLATS, 3);
  }
}
