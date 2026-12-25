package irvine.oeis.a352;

import irvine.oeis.base.BinaryWordNivenRuns;

/**
 * A352108 Numbers k such that k and k+1 are both lazy-tribonacci-Niven numbers (A352107).
 * @author Gregory Morse
 */
public class A352108 extends BinaryWordNivenRuns {

  /** Construct the sequence. */
  public A352108() {
    super(Language.NO_TRIPLE_ZEROS, 2);
  }
}
