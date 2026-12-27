package irvine.oeis.a097;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.base.DigitEdits;

/**
 * A097312 Numbers with property that can bring the first digit to the back of the number to get a prime (zeros are dropped).
 * @author Gregory Morse
 */
public class A097312 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A097312() {
    super(1, 1, n -> DigitEdits.rotateFirst(n).isPrime());
  }
}
