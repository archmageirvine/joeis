package irvine.oeis.a241;

import irvine.oeis.BallotExtrema;

/**
 * A241798 Number of ballot sequences of length n having exactly five descents.
 * @author Gregory Morse
 */
public class A241798 extends BallotExtrema {

  /** Construct the sequence. */
  public A241798() {
    super(9, Statistic.DESCENTS, 5);
  }
}
