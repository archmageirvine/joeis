package irvine.oeis.a352;

import irvine.oeis.base.GreedyNumerationNivenRuns;

/**
 * A352343 Numbers k such that k and k+1 are both lazy-Pell-Niven numbers (A352342).
 * @author Gregory Morse
 */
public class A352343 extends GreedyNumerationNivenRuns {

  /** Construct the sequence. */
  public A352343() {
    super(Type.LAZY_PELL, 2);
  }
}
