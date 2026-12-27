package irvine.oeis.a154;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A154650 Primes p such that 4*p^2-8*p-9 is a prime.
 * @author Gregory Morse
 */
public class A154650 extends FilterSequence {

  /** Construct the sequence. */
  public A154650() {
    super(1, new A000040(), n -> n.square().multiply(4).subtract(n.multiply(8)).subtract(9).isProbablePrime());
  }
}
