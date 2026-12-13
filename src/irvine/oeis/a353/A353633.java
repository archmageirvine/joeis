package irvine.oeis.a353;

import irvine.factor.util.PrimeShiftDivisors;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A353633
 * @author Gregory Morse
 */
public class A353633 extends LambdaSequence {

  /** Construct the sequence. */
  public A353633() {
    super(1, n -> PrimeShiftDivisors.unitary(Z.valueOf(n)) ? Z.ONE : Z.ZERO);
  }
}
