package irvine.oeis.a352;

import irvine.oeis.base.BinaryWordNivenRuns;

/**
 * A352092 Starts of runs of 4 consecutive tribonacci-Niven numbers (A352089).
 * @author Gregory Morse
 */
public class A352092 extends BinaryWordNivenRuns {

  /** Construct the sequence. */
  public A352092() {
    super(Language.NO_TRIPLE_ONES, 4);
  }
}
