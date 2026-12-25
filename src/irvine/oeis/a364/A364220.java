package irvine.oeis.a364;

import irvine.oeis.base.BinaryWordNivenRuns;

/**
 * A364220 Starts of runs of 5 consecutive integers that are Jacobsthal-Niven numbers (A364216).
 * @author Gregory Morse
 */
public class A364220 extends BinaryWordNivenRuns {

  /** Construct the sequence. */
  public A364220() {
    super(Language.EVEN_TRAILING_ZEROS, 5);
  }
}
