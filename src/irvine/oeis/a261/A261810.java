package irvine.oeis.a261;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A261810 n and (2*n^2 + 2*n - 1) are primes.
 * @author Gregory Morse
 */
public class A261810 extends FilterSequence {

  /** Construct the sequence. */
  public A261810() {
    super(1, new A000040(), n -> n.square().multiply(2).add(n.multiply(2)).subtract(1).isProbablePrime());
  }
}
