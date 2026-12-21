package irvine.oeis.a145;

import irvine.oeis.prime.SieveDeletionSequence;

/**
 * A145584 a(n) = number of numbers removed in step n of Eratosthenes's sieve for 2^6.
 * @author Gregory Morse
 */
public class A145584 extends SieveDeletionSequence {

  /** Construct the sequence. */
  public A145584() {
    super(64);
  }
}
