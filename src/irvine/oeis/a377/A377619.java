package irvine.oeis.a377;

import irvine.oeis.PrimeCompositeBalanceSequence;

/**
 * A377619 a(n) is the number of iterations of x -&gt; 5*x + 2 until (# composites reached) = (# primes reached), starting with prime(n).
 * @author Gregory Morse
 */
public class A377619 extends PrimeCompositeBalanceSequence {

  /** Construct the sequence. */
  public A377619() {
    super(0, 5, 2);
  }
}
