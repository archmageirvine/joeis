package irvine.oeis.a241;

import irvine.oeis.BallotExtrema;

/**
 * A241794 Number of ballot sequences of length n having exactly one descent.
 * @author Gregory Morse
 */
public class A241794 extends BallotExtrema {

  /** Construct the sequence. */
  public A241794() {
    super(3, Statistic.DESCENTS, 1);
  }
}
