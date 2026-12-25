package irvine.oeis.a352;

import irvine.oeis.base.GreedyNumerationNivenRuns;

/**
 * A352321 Numbers k such that k and k+1 are both Pell-Niven numbers (A352320).
 * @author Gregory Morse
 */
public class A352321 extends GreedyNumerationNivenRuns {

  /** Construct the sequence. */
  public A352321() {
    super(Type.PELL, 2);
  }
}
