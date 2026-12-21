package irvine.oeis.a377;

import irvine.oeis.PrimeCompositeBalanceSequence;

/**
 * A377621 a(n) is the number of iterations of x -&gt; 6*x - 1 until (# composites reached) = (# primes reached), starting with prime(n).
 * @author Gregory Morse
 */
public class A377621 extends PrimeCompositeBalanceSequence {

  /** Construct the sequence. */
  public A377621() {
    super(0, 6, -1);
  }
}
