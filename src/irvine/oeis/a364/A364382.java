package irvine.oeis.a364;

import irvine.oeis.base.GreedyNumerationNivenRuns;

/**
 * A364382 Starts of runs of 4 consecutive integers that are greedy Jacobsthal-Niven numbers (A364379).
 * @author Gregory Morse
 */
public class A364382 extends GreedyNumerationNivenRuns {

  /** Construct the sequence. */
  public A364382() {
    super(Type.JACOBSTHAL, 4);
  }
}
