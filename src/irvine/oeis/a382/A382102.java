package irvine.oeis.a382;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DigitEdits;

/**
 * A382102 Remove all occurrences of a digit from n such that the resulting number, formed by the remaining digits in their original order, is as small as possible. If no digits remain, a(n)=0.
 * @author Gregory Morse
 */
public class A382102 extends LambdaSequence {

  /** Construct the sequence. */
  public A382102() {
    super(1, n -> DigitEdits.extremeDigitRemoval(n, false));
  }
}
