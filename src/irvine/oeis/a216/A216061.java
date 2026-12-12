package irvine.oeis.a216;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A216061 Primes p such that p^3 + p + 1 is prime.
 * @author Gregory Morse
 */
public class A216061 extends FilterSequence {

  /** Construct the sequence. */
  public A216061() {
    super(1, new A000040(), k -> k.pow(3).add(k).add(1).isPrime());
  }
}
