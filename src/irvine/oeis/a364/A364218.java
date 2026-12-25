package irvine.oeis.a364;

import irvine.oeis.base.BinaryWordNivenRuns;

/**
 * A364218 Starts of runs of 3 consecutive integers that are Jacobsthal-Niven numbers (A364216).
 * @author Gregory Morse
 */
public class A364218 extends BinaryWordNivenRuns {

  /** Construct the sequence. */
  public A364218() {
    super(Language.EVEN_TRAILING_ZEROS, 3);
  }
}
