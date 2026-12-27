package irvine.oeis.a106;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A106483 Primes p such that 2*p^2 - 1 is also prime.
 * @author Gregory Morse
 */
public class A106483 extends FilterSequence {

  /** Construct the sequence. */
  public A106483() {
    super(1, new A000040(), n -> n.square().multiply(2).subtract(1).isProbablePrime());
  }
}
