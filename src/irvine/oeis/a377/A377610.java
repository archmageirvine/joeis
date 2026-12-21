package irvine.oeis.a377;

import irvine.oeis.PrimeCompositeBalanceSequence;

/**
 * A377610 a(n) is the number of iterations of x -&gt; 2*x - 3 until (# composites reached) = (# primes reached), starting with prime(n+2).
 * @author Gregory Morse
 */
public class A377610 extends PrimeCompositeBalanceSequence {

  /** Construct the sequence. */
  public A377610() {
    super(2, 2, -3);
  }
}
