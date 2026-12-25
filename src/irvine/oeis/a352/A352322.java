package irvine.oeis.a352;

import irvine.oeis.base.GreedyNumerationNivenRuns;

/**
 * A352322 Starts of runs of 3 consecutive Pell-Niven numbers (A352320).
 * @author Gregory Morse
 */
public class A352322 extends GreedyNumerationNivenRuns {

  /** Construct the sequence. */
  public A352322() {
    super(Type.PELL, 3);
  }
}
