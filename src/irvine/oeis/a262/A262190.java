package irvine.oeis.a262;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DigitSetRows;

/**
 * A262190 Number of distinct palindromes contained as substrings in the decimal representation of n.
 * @author Gregory Morse
 */
public class A262190 extends LambdaSequence {

  /** Construct the sequence. */
  public A262190() {
    super(0, n -> Z.valueOf(DigitSetRows.palindromes(n).length));
  }
}
