package irvine.oeis.a141;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DigitSetRows;

/**
 * A141346 Sum of the distinct digits of the prime factors of n.
 * @author Gregory Morse
 */
public class A141346 extends LambdaSequence {

  /** Construct the sequence. */
  public A141346() {
    super(1, n -> Z.valueOf(DigitSetRows.digitSum(DigitSetRows.primeFactorMask(n))));
  }
}
