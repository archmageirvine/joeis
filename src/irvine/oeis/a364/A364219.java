package irvine.oeis.a364;

import irvine.oeis.base.BinaryWordNivenRuns;

/**
 * A364219 Starts of runs of 4 consecutive integers that are Jacobsthal-Niven numbers (A364216).
 * @author Gregory Morse
 */
public class A364219 extends BinaryWordNivenRuns {

  /** Construct the sequence. */
  public A364219() {
    super(Language.EVEN_TRAILING_ZEROS, 4);
  }
}
