package irvine.oeis.a377;

import irvine.oeis.PrimeCompositeBalanceSequence;

/**
 * A377622 a(n) is the number of iterations of x -&gt; 6*x - 5 until (# composites reached) = (# primes reached), starting with prime(n).
 * @author Gregory Morse
 */
public class A377622 extends PrimeCompositeBalanceSequence {

  /** Construct the sequence. */
  public A377622() {
    super(0, 6, -5);
  }
}
