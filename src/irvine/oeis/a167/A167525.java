package irvine.oeis.a167;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A167525 Primes p such that p and 3*p^2+3*p+1 are both prime.
 * @author Gregory Morse
 */
public class A167525 extends FilterSequence {

  /** Construct the sequence. */
  public A167525() {
    super(1, new A000040(), n -> n.square().multiply(3).add(n.multiply(3)).add(1).isProbablePrime());
  }
}
