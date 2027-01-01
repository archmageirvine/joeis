package irvine.oeis.a137;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A137657 Primes that are simultaneously of the forms 24i+7 and 7j+24.
 * @author Gregory Morse
 */
public class A137657 extends FilterSequence {

  /** Construct the sequence. */
  public A137657() {
    super(1, new A000040(), k -> k.mod(168) == 31);
  }
}
