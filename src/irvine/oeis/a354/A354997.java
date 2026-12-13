package irvine.oeis.a354;

import irvine.factor.util.PrimeShiftDivisors;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A354997 a(n) = A351547(n) / A351546(n).
 * @author Gregory Morse
 */
public class A354997 extends LambdaSequence {

  /** Construct the sequence. */
  public A354997() {
    super(1, n -> PrimeShiftDivisors.product(Z.valueOf(n), PrimeShiftDivisors.Part.INSUFFICIENT));
  }
}
