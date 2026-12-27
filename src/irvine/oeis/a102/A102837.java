package irvine.oeis.a102;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.base.DigitEdits;

/**
 * A102837 Numbers with property that can bring the first digit to the back of the number to get a square (zeros are dropped).
 * @author Gregory Morse
 */
public class A102837 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A102837() {
    super(1, 1, n -> DigitEdits.rotateFirst(n).isSquare());
  }
}
