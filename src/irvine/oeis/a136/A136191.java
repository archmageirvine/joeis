package irvine.oeis.a136;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A136191 Primes p such that 2p-3 and 2p+3 are both prime (A092110), with last decimal being 3.
 * @author Gregory Morse
 */
public class A136191 extends FilterSequence {

  /** Construct the sequence. */
  public A136191() {
    super(1, new A000040(), k -> k.mod(10) == 3 && k.multiply2().subtract(3).isProbablePrime() && k.multiply2().add(3).isProbablePrime());
  }
}
