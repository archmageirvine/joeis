package irvine.oeis.a155;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A155772 Primes p such that 2*p^2+2*p-41 is a prime.
 * @author Gregory Morse
 */
public class A155772 extends FilterSequence {

  /** Construct the sequence. */
  public A155772() {
    super(1, new A000040().skip(2), n -> n.square().multiply(2).add(n.multiply(2)).subtract(41).isProbablePrime());
  }
}
