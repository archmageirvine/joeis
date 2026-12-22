package irvine.oeis.a145;

import irvine.oeis.prime.SieveDeletionSequence;

/**
 * A145583 a(n) = number of numbers removed in the n-th step of Eratosthenes's sieve for 10^2.
 * @author Gregory Morse
 */
public class A145583 extends SieveDeletionSequence {

  /** Construct the sequence. */
  public A145583() {
    super(100);
  }
}
