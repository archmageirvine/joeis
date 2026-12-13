package irvine.oeis.a351;

import irvine.factor.util.PrimeShiftDivisors;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A351546
 * @author Gregory Morse
 */
public class A351546 extends LambdaSequence {

  /**
   * Return the largest unitary divisor of sigma(n) coprime to its prime shift.
   * @param n positive input
   * @return the coprime part
   */
  public static Z coprimePart(final Z n) {
    return PrimeShiftDivisors.product(n, PrimeShiftDivisors.Part.COPRIME);
  }

  /** Construct the sequence. */
  public A351546() {
    super(1, n -> coprimePart(Z.valueOf(n)));
  }
}
