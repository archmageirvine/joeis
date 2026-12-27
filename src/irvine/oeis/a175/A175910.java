package irvine.oeis.a175;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DigitEdits;

/**
 * A175910 Take the left or right binary concatenation of the numbers 1 to n, whichever is greater, delete digits identical to corresponding digits in the other concatenation, condense the remaining digits, and convert to decimal.
 * @author Gregory Morse
 */
public class A175910 extends LambdaSequence {

  /** Construct the sequence. */
  public A175910() {
    super(1, DigitEdits::binaryConcatenationDifference);
  }
}
