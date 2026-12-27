package irvine.oeis.a230;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DigitSetRows;

/**
 * A230959 If n is pandigital then 0 else (digits not occurring in decimal representation of n, arranged in decreasing order).
 * @author Gregory Morse
 */
public class A230959 extends LambdaSequence {

  /** Construct the sequence. */
  public A230959() {
    super(0, n -> DigitSetRows.descendingMask(1023 ^ DigitSetRows.mask(Z.valueOf(n))));
  }
}
