package irvine.oeis.a377;

import irvine.oeis.PrimeCompositeBalanceSequence;

/**
 * A377616 a(n) is the number of iterations of x -&gt; 3*x + 2 until (# composites reached) = (# primes reached), starting with prime(n).
 * @author Gregory Morse
 */
public class A377616 extends PrimeCompositeBalanceSequence {

  /** Construct the sequence. */
  public A377616() {
    super(0, 3, 2);
  }
}
