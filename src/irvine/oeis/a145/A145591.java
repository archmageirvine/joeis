package irvine.oeis.a145;

import irvine.oeis.prime.SieveDeletionSequence;

/**
 * A145591 a(n)=number of numbers removed in each step of Eratosthenes's sieve for 2^13.
 * @author Gregory Morse
 */
public class A145591 extends SieveDeletionSequence {

  /** Construct the sequence. */
  public A145591() {
    super(8192);
  }
}
