package irvine.oeis.a171;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DigitSetRows;

/**
 * A171586 Squares divisible by at least two of their distinct digits &gt;1.
 * @author Gregory Morse
 */
public class A171586 extends FilterSequence {

  /** Construct the sequence. */
  public A171586() {
    super(1, new LambdaSequence(1, n -> Z.valueOf(n).square()), DigitSetRows::divisibleByTwoDigits);
  }
}
