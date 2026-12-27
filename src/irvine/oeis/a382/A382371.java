package irvine.oeis.a382;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DigitEdits;

/**
 * A382371 Remove all occurrences of a digit from n such that the resulting number, formed by the remaining digits in their original order, is as large as possible. If no digits remain, a(n)=0.
 * @author Gregory Morse
 */
public class A382371 extends LambdaSequence {

  /** Construct the sequence. */
  public A382371() {
    super(1, n -> DigitEdits.extremeDigitRemoval(n, true));
  }
}
