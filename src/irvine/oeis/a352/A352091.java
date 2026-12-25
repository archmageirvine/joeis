package irvine.oeis.a352;

import irvine.oeis.base.BinaryWordNivenRuns;

/**
 * A352091 Starts of runs of 3 consecutive tribonacci-Niven numbers (A352089).
 * @author Gregory Morse
 */
public class A352091 extends BinaryWordNivenRuns {

  /** Construct the sequence. */
  public A352091() {
    super(Language.NO_TRIPLE_ONES, 3);
  }
}
