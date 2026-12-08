package irvine.oeis.a376;

import irvine.oeis.GreedyCoprimeSequence;

/**
 * A376194 a(n) = smallest number missing from A375564 after A375564(n) has been found.
 * @author Gregory Morse
 */
public class A376194 extends GreedyCoprimeSequence {

  /** Construct the sequence. */
  public A376194() {
    super(Rule.PRIME_SWITCH, Measure.LEAST_AFTER);
  }
}
