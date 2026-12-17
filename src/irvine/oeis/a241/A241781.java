package irvine.oeis.a241;

import irvine.oeis.BallotExtrema;

/**
 * A241781 Number of standard Young tableaux with n cells and exactly ten successions.
 * @author Gregory Morse
 */
public class A241781 extends BallotExtrema {

  /** Construct the sequence. */
  public A241781() {
    super(11, Statistic.FLATS, 10);
  }
}
