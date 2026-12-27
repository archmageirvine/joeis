package irvine.oeis.a258;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A258992 Primes p such that p^2 - 8 is also prime.
 * @author Gregory Morse
 */
public class A258992 extends FilterSequence {

  /** Construct the sequence. */
  public A258992() {
    super(1, new A000040(), n -> n.square().subtract(8).isProbablePrime());
  }
}
