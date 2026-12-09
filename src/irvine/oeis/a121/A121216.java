package irvine.oeis.a121;

import irvine.oeis.GreedyCoprimeSequence;

/**
 * A121216 a(1)=1, a(2) = 2; thereafter a(n) = the smallest positive integer which does not occur earlier in the sequence and which is coprime to a(n-2).
 * sequence and which is coprime to a(n-2).
 * @author Gregory Morse
 */
public class A121216 extends GreedyCoprimeSequence {

  /** Construct the sequence. */
  public A121216() {
    super(Rule.SECOND_PREVIOUS, Measure.TERM);
  }
}
