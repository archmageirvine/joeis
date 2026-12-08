package irvine.oeis.a352;

import irvine.oeis.GreedyCoprimeSequence;

/**
 * A352928 The smallest unused number when A093714(n) is being calculated.
 * @author Gregory Morse
 */
public class A352928 extends GreedyCoprimeSequence {

  /** Construct the sequence. */
  public A352928() {
    super(Rule.SKIP_SUCCESSOR, Measure.LEAST_BEFORE);
  }
}
