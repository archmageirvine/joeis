package irvine.oeis.a353;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a351.PrimeShiftDivisors;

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
