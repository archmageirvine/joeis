package irvine.oeis.a351;

import irvine.oeis.base.LucasNivenRuns;

/**
 * A351721 Starts of runs of 3 consecutive lazy-Lucas-Niven numbers (A351719).
 * @author Gregory Morse
 */
public class A351721 extends LucasNivenRuns {

  /** Construct the sequence. */
  public A351721() {
    super(true, 3);
  }
}
