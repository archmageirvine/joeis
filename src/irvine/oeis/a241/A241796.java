package irvine.oeis.a241;

import irvine.oeis.BallotExtrema;

/**
 * A241796 Number of ballot sequences of length n having exactly three descents.
 * @author Gregory Morse
 */
public class A241796 extends BallotExtrema {

  /** Construct the sequence. */
  public A241796() {
    super(6, Statistic.DESCENTS, 3);
  }
}
