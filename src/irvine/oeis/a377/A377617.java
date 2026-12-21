package irvine.oeis.a377;

import irvine.oeis.PrimeCompositeBalanceSequence;

/**
 * A377617 a(n) is the number of iterations of x -&gt; 3*x + 4 until (# composites reached) = (# primes reached), starting with prime(n).
 * @author Gregory Morse
 */
public class A377617 extends PrimeCompositeBalanceSequence {

  /** Construct the sequence. */
  public A377617() {
    super(0, 3, 4);
  }
}
