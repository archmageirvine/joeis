package irvine.oeis.a361;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.base.CarrylessDigitArithmetic;

/**
 * A361351 Carryless n-th powers of n base 10.
 * @author Gregory Morse
 */
public class A361351 extends LambdaSequence {

  /** Construct the sequence. */
  public A361351() {
    super(0, n -> CarrylessDigitArithmetic.decimalPower(Z.valueOf(n), n));
  }
}
