package irvine.oeis.a241;

import irvine.oeis.BallotExtrema;

/**
 * A241800 Number of ballot sequences of length n having exactly seven descents.
 * @author Gregory Morse
 */
public class A241800 extends BallotExtrema {

  /** Construct the sequence. */
  public A241800() {
    super(12, Statistic.DESCENTS, 7);
  }
}
