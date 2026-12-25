package irvine.oeis.a364;

import irvine.oeis.base.GreedyNumerationNivenRuns;

/**
 * A364383 Starts of runs of 5 consecutive integers that are greedy Jacobsthal-Niven numbers (A364379).
 * @author Gregory Morse
 */
public class A364383 extends GreedyNumerationNivenRuns {

  /** Construct the sequence. */
  public A364383() {
    super(Type.JACOBSTHAL, 5);
  }
}
