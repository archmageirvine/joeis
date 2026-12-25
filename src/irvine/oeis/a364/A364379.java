package irvine.oeis.a364;

import irvine.oeis.base.GreedyNumerationNivenRuns;

/**
 * A364379 Greedy Jacobsthal-Niven numbers: numbers that are divisible by the sum of the digits in their representation in Jacobsthal greedy base (A265747).
 * @author Gregory Morse
 */
public class A364379 extends GreedyNumerationNivenRuns {

  /** Construct the sequence. */
  public A364379() {
    super(Type.JACOBSTHAL, 1);
  }
}
