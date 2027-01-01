package irvine.oeis.a345;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A345335 Primes p such that A014499(k) / A000120(k) is an integer, where k = A000720(p).
 * @author Gregory Morse
 */
public class A345335 extends FilterSequence {

  /** Construct the sequence. */
  public A345335() {
    super(1, new A000040(), (k, p) -> p.bitCount() % Integer.bitCount(k) == 0);
  }
}
