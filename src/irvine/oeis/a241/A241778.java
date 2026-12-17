package irvine.oeis.a241;

import irvine.oeis.BallotExtrema;

/**
 * A241778 Number of standard Young tableaux with n cells and exactly seven successions.
 * @author Gregory Morse
 */
public class A241778 extends BallotExtrema {

  /** Construct the sequence. */
  public A241778() {
    super(8, Statistic.FLATS, 7);
  }
}
