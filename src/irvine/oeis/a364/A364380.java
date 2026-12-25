package irvine.oeis.a364;

import irvine.oeis.base.GreedyNumerationNivenRuns;

/**
 * A364380 Numbers k such that k and k+1 are both greedy Jacobsthal-Niven numbers (A364379).
 * @author Gregory Morse
 */
public class A364380 extends GreedyNumerationNivenRuns {

  /** Construct the sequence. */
  public A364380() {
    super(Type.JACOBSTHAL, 2);
  }
}
