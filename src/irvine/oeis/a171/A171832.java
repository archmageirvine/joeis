package irvine.oeis.a171;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A171832 Primes p such that p and 5*p^2+5*p-1 are both prime.
 * @author Gregory Morse
 */
public class A171832 extends FilterSequence {

  /** Construct the sequence. */
  public A171832() {
    super(1, new A000040(), n -> n.square().multiply(5).add(n.multiply(5)).subtract(1).isProbablePrime());
  }
}
