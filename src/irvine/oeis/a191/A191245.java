package irvine.oeis.a191;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A191245 Primes that remain prime if the bit pattern 10 is attached as the most-significant bits to their binary representation.
 * @author Gregory Morse
 */
public class A191245 extends FilterSequence {

  /** Construct the sequence. */
  public A191245() {
    super(1, new A000040(), p -> p.setBit(p.bitLength() + 1).isProbablePrime());
  }
}
