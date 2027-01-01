package irvine.oeis.a267;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A267550 Primes p such that p (mod 3) = p (mod 5) = p (mod 7).
 * @author Gregory Morse
 */
public class A267550 extends FilterSequence {

  /** Construct the sequence. */
  public A267550() {
    super(1, new A000040(), k -> {
      final long r = k.mod(105);
      return r == 1 || r == 2;
    });
  }
}
