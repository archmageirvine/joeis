package irvine.oeis.a377;

import irvine.oeis.PrimeCompositeBalanceSequence;

/**
 * A377614 a(n) is the number of iterations of x -&gt; 2*x + 5 until (# composites reached) = (# primes reached), starting with prime(n).
 * @author Gregory Morse
 */
public class A377614 extends PrimeCompositeBalanceSequence {

  /** Construct the sequence. */
  public A377614() {
    super(0, 2, 5);
  }
}
