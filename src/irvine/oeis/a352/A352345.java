package irvine.oeis.a352;

import irvine.oeis.base.GreedyNumerationNivenRuns;

/**
 * A352345 Starts of runs of 4 consecutive lazy-Pell-Niven numbers (A352342).
 * @author Gregory Morse
 */
public class A352345 extends GreedyNumerationNivenRuns {

  /** Construct the sequence. */
  public A352345() {
    super(Type.LAZY_PELL, 4);
  }
}
