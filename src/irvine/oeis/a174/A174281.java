package irvine.oeis.a174;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A174281 Primes p such that 20*p^2+32*p+13 is also prime.
 * @author Gregory Morse
 */
public class A174281 extends FilterSequence {

  /** Construct the sequence. */
  public A174281() {
    super(1, new A000040(), n -> n.square().multiply(20).add(n.multiply(32)).add(13).isProbablePrime());
  }
}
