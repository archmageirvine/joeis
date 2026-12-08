package irvine.oeis.a353;

import irvine.oeis.GreedyCoprimeSequence;

/**
 * A353705 The smallest unused number when A121216(n) is being calculated.
 * @author Gregory Morse
 */
public class A353705 extends GreedyCoprimeSequence {

  /** Construct the sequence. */
  public A353705() {
    super(Rule.SECOND_PREVIOUS, Measure.LEAST_BEFORE);
  }
}
