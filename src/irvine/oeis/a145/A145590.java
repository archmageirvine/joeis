package irvine.oeis.a145;

import irvine.oeis.prime.SieveDeletionSequence;

/**
 * A145590 a(n)=number of numbers removed in each step of Eratosthenes's sieve for 2^12.
 * @author Gregory Morse
 */
public class A145590 extends SieveDeletionSequence {

  /** Construct the sequence. */
  public A145590() {
    super(4096);
  }
}
