package irvine.oeis.a103;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A103776 Primes p such that 8*p^2 + 4*p + 1 is also prime.
 * @author Gregory Morse
 */
public class A103776 extends FilterSequence {

  /** Construct the sequence. */
  public A103776() {
    super(1, new A000040(), n -> n.square().multiply(8).add(n.multiply(4)).add(1).isProbablePrime());
  }
}
