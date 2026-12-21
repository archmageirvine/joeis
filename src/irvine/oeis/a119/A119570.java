package irvine.oeis.a119;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A119570 Primes p such that p^2 - p - 1 is not prime.
 * @author Gregory Morse
 */
public class A119570 extends FilterSequence {

  /** Construct the sequence. */
  public A119570() {
    super(1, new A000040(), p -> !p.square().subtract(p).subtract(1).isProbablePrime());
  }
}
