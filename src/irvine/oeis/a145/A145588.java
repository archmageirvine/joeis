package irvine.oeis.a145;

import irvine.oeis.prime.SieveDeletionSequence;

/**
 * A145588 a(n) = number of numbers removed in each step of Eratosthenes's sieve for 2^10.
 * @author Gregory Morse
 */
public class A145588 extends SieveDeletionSequence {

  /** Construct the sequence. */
  public A145588() {
    super(1024);
  }
}
