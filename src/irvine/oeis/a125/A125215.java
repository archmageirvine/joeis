package irvine.oeis.a125;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A125215 Semiprimes s such that s-/+2 are primes.
 * @author Gregory Morse
 */
public class A125215 extends FilterSequence {

  /** Construct the sequence. */
  public A125215() {
    super(1, new A001358(), n -> n.subtract(2).isProbablePrime() && n.add(2).isProbablePrime());
  }
}
