package irvine.oeis.a364;

import irvine.oeis.base.GreedyNumerationNivenRuns;

/**
 * A364381 Starts of runs of 3 consecutive integers that are greedy Jacobsthal-Niven numbers (A364379).
 * @author Gregory Morse
 */
public class A364381 extends GreedyNumerationNivenRuns {

  /** Construct the sequence. */
  public A364381() {
    super(Type.JACOBSTHAL, 3);
  }
}
