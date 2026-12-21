package irvine.oeis.a377;

import irvine.oeis.PrimeCompositeBalanceSequence;

/**
 * A377615 a(n) is the number of iterations of x -&gt; 2*x + 7 until (# composites reached) = (# primes reached), starting with prime(n).
 * @author Gregory Morse
 */
public class A377615 extends PrimeCompositeBalanceSequence {

  /** Construct the sequence. */
  public A377615() {
    super(0, 2, 7);
  }
}
