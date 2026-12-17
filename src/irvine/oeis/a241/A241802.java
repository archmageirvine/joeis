package irvine.oeis.a241;

import irvine.oeis.BallotExtrema;

/**
 * A241802 Number of ballot sequences of length n having exactly nine descents.
 * @author Gregory Morse
 */
public class A241802 extends BallotExtrema {

  /** Construct the sequence. */
  public A241802() {
    super(14, Statistic.DESCENTS, 9);
  }
}
