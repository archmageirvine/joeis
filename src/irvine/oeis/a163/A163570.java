package irvine.oeis.a163;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A163570 Primes p such that p^6-6 is also prime.
 * @author Gregory Morse
 */
public class A163570 extends FilterSequence {

  /** Construct the sequence. */
  public A163570() {
    super(1, new A000040(), n -> n.pow(6).subtract(6).isProbablePrime());
  }
}
