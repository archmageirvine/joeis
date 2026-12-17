package irvine.oeis.a241;

import irvine.oeis.BallotExtrema;

/**
 * A241799 Number of ballot sequences of length n having exactly six descents.
 * @author Gregory Morse
 */
public class A241799 extends BallotExtrema {

  /** Construct the sequence. */
  public A241799() {
    super(10, Statistic.DESCENTS, 6);
  }
}
