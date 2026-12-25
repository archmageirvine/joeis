package irvine.oeis.a352;

import irvine.oeis.base.BinaryWordNivenRuns;

/**
 * A352109 Starts of runs of 3 consecutive lazy-tribonacci-Niven numbers (A352107).
 * @author Gregory Morse
 */
public class A352109 extends BinaryWordNivenRuns {

  /** Construct the sequence. */
  public A352109() {
    super(Language.NO_TRIPLE_ZEROS, 3);
  }
}
