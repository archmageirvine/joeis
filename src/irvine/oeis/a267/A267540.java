package irvine.oeis.a267;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A267540 Primes p such that p (mod 3) = p (mod 5).
 * @author Gregory Morse
 */
public class A267540 extends FilterSequence {

  /** Construct the sequence. */
  public A267540() {
    super(1, new A000040(), p -> p.mod(3) == p.mod(5));
  }
}
