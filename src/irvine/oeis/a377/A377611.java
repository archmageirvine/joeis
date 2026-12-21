package irvine.oeis.a377;

import irvine.oeis.PrimeCompositeBalanceSequence;

/**
 * A377611 a(n) is the number of iterations of x -&gt; 2*x - 5 until (# composites reached) = (# primes reached), starting with prime(n+4).
 * @author Gregory Morse
 */
public class A377611 extends PrimeCompositeBalanceSequence {

  /** Construct the sequence. */
  public A377611() {
    super(4, 2, -5);
  }
}
