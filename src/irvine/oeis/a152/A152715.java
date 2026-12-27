package irvine.oeis.a152;

import irvine.oeis.FilterSequence;
import irvine.oeis.a065.A065049;

/**
 * A152715 Primes in A065049 which are not in A139370.
 * @author Gregory Morse
 */
public class A152715 extends FilterSequence {

  /** Construct the sequence. */
  public A152715() {
    super(1, new A065049(), p -> Long.bitCount(p.longValueExact() & 0x5555555555555555L) >= Long.bitCount(p.longValueExact() & 0xAAAAAAAAAAAAAAAAL));
  }
}
