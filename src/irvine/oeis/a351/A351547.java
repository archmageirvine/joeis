package irvine.oeis.a351;

import irvine.factor.util.PrimeShiftDivisors;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A351547 a(n) = sigma(n) / A351545(n).
 * @author Gregory Morse
 */
public class A351547 extends LambdaSequence {

  /** Construct the sequence. */
  public A351547() {
    super(1, n -> PrimeShiftDivisors.product(Z.valueOf(n), PrimeShiftDivisors.Part.REMAINDER));
  }
}
