package irvine.oeis.a352;

import irvine.oeis.base.BinaryWordNivenRuns;

/**
 * A352090 Numbers k such that k and k+1 are both tribonacci-Niven numbers (A352089).
 * @author Gregory Morse
 */
public class A352090 extends BinaryWordNivenRuns {

  /** Construct the sequence. */
  public A352090() {
    super(Language.NO_TRIPLE_ONES, 2);
  }
}
