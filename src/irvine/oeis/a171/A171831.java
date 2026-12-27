package irvine.oeis.a171;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A171831 Primes p such that p and 3*p^2+3*p-1 are both prime.
 * @author Gregory Morse
 */
public class A171831 extends FilterSequence {

  /** Construct the sequence. */
  public A171831() {
    super(1, new A000040(), n -> n.square().multiply(3).add(n.multiply(3)).subtract(1).isProbablePrime());
  }
}
