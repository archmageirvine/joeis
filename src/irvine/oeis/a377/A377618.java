package irvine.oeis.a377;

import irvine.oeis.PrimeCompositeBalanceSequence;

/**
 * A377618 a(n) is the number of iterations of x -&gt; 4*x - 1 until (# composites reached) = (# primes reached), starting with prime(n).
 * @author Gregory Morse
 */
public class A377618 extends PrimeCompositeBalanceSequence {

  /** Construct the sequence. */
  public A377618() {
    super(0, 4, -1);
  }
}
