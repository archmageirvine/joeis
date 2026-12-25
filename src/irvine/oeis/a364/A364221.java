package irvine.oeis.a364;

import irvine.oeis.base.BinaryWordNivenRuns;

/**
 * A364221 Starts of runs of 6 consecutive integers that are Jacobsthal-Niven numbers (A364216).
 * @author Gregory Morse
 */
public class A364221 extends BinaryWordNivenRuns {

  /** Construct the sequence. */
  public A364221() {
    super(Language.EVEN_TRAILING_ZEROS, 6);
  }
}
