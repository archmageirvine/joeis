package irvine.oeis.a238;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A238083 Primes p such that p^4 - p^3 + 1 is also prime.
 * @author Gregory Morse
 */
public class A238083 extends FilterSequence {

  /** Construct the sequence. */
  public A238083() {
    super(1, new A000040(), n -> n.pow(4).subtract(n.pow(3)).add(1).isProbablePrime());
  }
}
