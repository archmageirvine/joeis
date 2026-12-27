package irvine.oeis.a154;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A154319 Primes p such that p^2 + 2*p - 4 is also prime.
 * @author Gregory Morse
 */
public class A154319 extends FilterSequence {

  /** Construct the sequence. */
  public A154319() {
    super(1, new A000040(), n -> n.square().add(n.multiply(2)).subtract(4).isProbablePrime());
  }
}
