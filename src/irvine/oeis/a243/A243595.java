package irvine.oeis.a243;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A243595 Primes p such that 3 + 2*p^2 is also prime.
 * @author Gregory Morse
 */
public class A243595 extends FilterSequence {

  /** Construct the sequence. */
  public A243595() {
    super(1, new A000040(), n -> n.square().multiply(2).add(3).isProbablePrime());
  }
}
