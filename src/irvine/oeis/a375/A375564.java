package irvine.oeis.a375;

import irvine.oeis.GreedyCoprimeSequence;

/**
 * A375564 a(1) = 1, a(2) = 2; for n &gt; 2, a(n) is the smallest unused positive number that is coprime to a(n-1) if a(n-1) is prime, otherwise a(n) shares a factor with a(n-1).
 * if a(n-1) is prime, otherwise a(n) shares a factor with a(n-1).
 * @author Gregory Morse
 */
public class A375564 extends GreedyCoprimeSequence {

  /** Construct the sequence. */
  public A375564() {
    super(Rule.PRIME_SWITCH, Measure.TERM);
  }
}
