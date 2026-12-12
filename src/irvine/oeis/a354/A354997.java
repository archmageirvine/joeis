package irvine.oeis.a354;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a351.PrimeShiftDivisors;

/**
 * A354997
 * @author Gregory Morse
 */
public class A354997 extends LambdaSequence {

  /** Construct the sequence. */
  public A354997() {
    super(1, n -> PrimeShiftDivisors.product(Z.valueOf(n), PrimeShiftDivisors.Part.INSUFFICIENT));
  }
}
