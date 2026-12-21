package irvine.oeis.a377;

import irvine.oeis.PrimeCompositeBalanceSequence;

/**
 * A377613 a(n) is the number of iterations of x -&gt; 2*x + 3 until (# composites reached) = (# primes reached), starting with prime(n).
 * @author Gregory Morse
 */
public class A377613 extends PrimeCompositeBalanceSequence {

  /** Construct the sequence. */
  public A377613() {
    super(0, 2, 3);
  }
}
