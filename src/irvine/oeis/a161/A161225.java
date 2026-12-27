package irvine.oeis.a161;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DigitEdits;

/**
 * A161225 a(n) = number of distinct integers that can be constructed by removing one or more 0's from the binary representation of n, and concatenating while leaving the remaining digits in their same order.
 * @author Gregory Morse
 */
public class A161225 extends LambdaSequence {

  /** Construct the sequence. */
  public A161225() {
    super(1, DigitEdits::binaryZeroDeletions);
  }
}
