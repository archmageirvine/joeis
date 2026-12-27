package irvine.oeis.a270;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DigitEdits;

/**
 * A270172 Number of steps required to reach a single-digit number when successively increasing all digits of n by 1 simultaneously and removing leading zeros (9 becomes 0).
 * @author Gregory Morse
 */
public class A270172 extends LambdaSequence {

  /** Construct the sequence. */
  public A270172() {
    super(0, DigitEdits::increaseDigits);
  }
}
