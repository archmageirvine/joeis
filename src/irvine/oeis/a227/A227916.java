package irvine.oeis.a227;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.base.DigitEdits;

/**
 * A227916 Primes that remain prime when the leftmost digit is removed.
 * @author Gregory Morse
 */
public class A227916 extends FilterSequence {

  /** Construct the sequence. */
  public A227916() {
    super(1, new A000040(), p -> DigitEdits.dropFirst(p.toString()).isPrime());
  }
}
