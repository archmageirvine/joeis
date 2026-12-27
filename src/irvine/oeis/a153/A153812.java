package irvine.oeis.a153;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A153812 Primes p such that 6*p^2+1 is also prime.
 * @author Gregory Morse
 */
public class A153812 extends FilterSequence {

  /** Construct the sequence. */
  public A153812() {
    super(1, new A000040(), n -> n.square().multiply(6).add(1).isProbablePrime());
  }
}
