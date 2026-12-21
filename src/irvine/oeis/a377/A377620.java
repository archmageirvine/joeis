package irvine.oeis.a377;

import irvine.oeis.PrimeCompositeBalanceSequence;

/**
 * A377620 a(n) is the number of iterations of x -&gt; 5*x + 4 until (# composites reached) = (# primes reached), starting with prime(n).
 * @author Gregory Morse
 */
public class A377620 extends PrimeCompositeBalanceSequence {

  /** Construct the sequence. */
  public A377620() {
    super(0, 5, 4);
  }
}
