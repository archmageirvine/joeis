package irvine.oeis.a083;

import irvine.oeis.FilterSequence;

/**
 * A083139 Primes in A083137.
 * @author Georg Fischer
 */
public class A083139 extends FilterSequence {

  /** Construct the sequence. */
  public A083139() {
    super(1, new A083137(), PRIME);
  }
}
