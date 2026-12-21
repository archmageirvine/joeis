package irvine.oeis.a145;

import irvine.oeis.prime.SieveDeletionSequence;

/**
 * A145536 a(n) is the number of numbers removed in each step of Eratosthenes's sieve for 9!.
 * @author Gregory Morse
 */
public class A145536 extends SieveDeletionSequence {

  /** Construct the sequence. */
  public A145536() {
    super(362880);
  }
}
