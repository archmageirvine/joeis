package irvine.oeis.a364;

import irvine.oeis.base.BinaryWordNivenRuns;

/**
 * A364217 Numbers k such that k and k+1 are both Jacobsthal-Niven numbers (A364216).
 * @author Gregory Morse
 */
public class A364217 extends BinaryWordNivenRuns {

  /** Construct the sequence. */
  public A364217() {
    super(Language.EVEN_TRAILING_ZEROS, 2);
  }
}
