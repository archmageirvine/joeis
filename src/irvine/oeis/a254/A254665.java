package irvine.oeis.a254;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A254665 Primes prime(n) such that prime(n) + 7*n is also prime.
 * @author Gregory Morse
 */
public class A254665 extends FilterSequence {

  /** Construct the sequence. */
  public A254665() {
    super(1, new A000040(), (n, p) -> p.add(7L * n).isProbablePrime());
  }
}
