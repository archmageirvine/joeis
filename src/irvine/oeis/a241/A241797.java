package irvine.oeis.a241;

import irvine.oeis.BallotExtrema;

/**
 * A241797 Number of ballot sequences of length n having exactly four descents.
 * @author Gregory Morse
 */
public class A241797 extends BallotExtrema {

  /** Construct the sequence. */
  public A241797() {
    super(8, Statistic.DESCENTS, 4);
  }
}
