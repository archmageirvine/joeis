package irvine.oeis.a352;

import irvine.oeis.base.GreedyNumerationNivenRuns;

/**
 * A352344 Starts of runs of 3 consecutive lazy-Pell-Niven numbers (A352342).
 * @author Gregory Morse
 */
public class A352344 extends GreedyNumerationNivenRuns {

  /** Construct the sequence. */
  public A352344() {
    super(Type.LAZY_PELL, 3);
  }
}
