package irvine.oeis.a241;

import irvine.oeis.BallotExtrema;

/**
 * A241779 Number of standard Young tableaux with n cells and exactly eight successions.
 * @author Gregory Morse
 */
public class A241779 extends BallotExtrema {

  /** Construct the sequence. */
  public A241779() {
    super(9, Statistic.FLATS, 8);
  }
}
