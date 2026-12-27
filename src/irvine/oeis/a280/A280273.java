package irvine.oeis.a280;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A280273 Primes p such that 8p^2 - 7p + 2 is also prime.
 * @author Gregory Morse
 */
public class A280273 extends FilterSequence {

  /** Construct the sequence. */
  public A280273() {
    super(1, new A000040(), n -> n.square().multiply(8).subtract(n.multiply(7)).add(2).isProbablePrime());
  }
}
