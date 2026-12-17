package irvine.oeis.a241;

import irvine.oeis.BallotExtrema;

/**
 * A241801 Number of ballot sequences of length n having exactly eight descents.
 * @author Gregory Morse
 */
public class A241801 extends BallotExtrema {

  /** Construct the sequence. */
  public A241801() {
    super(13, Statistic.DESCENTS, 8);
  }
}
