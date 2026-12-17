package irvine.oeis.a241;

import irvine.oeis.BallotExtrema;

/**
 * A241803 Number of ballot sequences of length n having exactly ten descents.
 * @author Gregory Morse
 */
public class A241803 extends BallotExtrema {

  /** Construct the sequence. */
  public A241803() {
    super(15, Statistic.DESCENTS, 10);
  }
}
