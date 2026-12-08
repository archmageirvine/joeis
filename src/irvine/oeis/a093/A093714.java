package irvine.oeis.a093;

import irvine.oeis.GreedyCoprimeSequence;

/**
 * A093714 a(n) = smallest number coprime to a(n-1), not equal to a(n-1)+1, and not occurring earlier; a(1)=1.
 * @author Gregory Morse
 */
public class A093714 extends GreedyCoprimeSequence {

  /** Construct the sequence. */
  public A093714() {
    super(Rule.SKIP_SUCCESSOR, Measure.TERM);
  }
}
