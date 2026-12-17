package irvine.oeis.a241;

import irvine.oeis.BallotExtrema;

/**
 * A241795 Number of ballot sequences of length n having exactly two descents.
 * @author Gregory Morse
 */
public class A241795 extends BallotExtrema {

  /** Construct the sequence. */
  public A241795() {
    super(5, Statistic.DESCENTS, 2);
  }
}
