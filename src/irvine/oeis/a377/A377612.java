package irvine.oeis.a377;

import irvine.oeis.PrimeCompositeBalanceSequence;

/**
 * A377612 a(n) is the number of iterations of x -&gt; 2*x + 1 until (# composites reached) = (# primes reached), starting with prime(n).
 * @author Gregory Morse
 */
public class A377612 extends PrimeCompositeBalanceSequence {

  /** Construct the sequence. */
  public A377612() {
    super(0, 2, 1);
  }
}
