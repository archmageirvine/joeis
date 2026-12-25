package irvine.oeis.a352;

import irvine.oeis.base.GreedyNumerationNivenRuns;

/**
 * A352320 Pell-Niven numbers: numbers that are divisible by the sum of the digits in their minimal (or greedy) representation in terms of the Pell numbers (A317204).
 * @author Gregory Morse
 */
public class A352320 extends GreedyNumerationNivenRuns {

  /** Construct the sequence. */
  public A352320() {
    super(Type.PELL, 1);
  }
}
