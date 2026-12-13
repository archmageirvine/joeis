package irvine.oeis.a169;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.base.CarrylessDigitArithmetic;

/**
 * A169886 Fourth powers (n * n * n * n) in carryless arithmetic mod 10.
 * @author Gregory Morse
 */
public class A169886 extends LambdaSequence {

  /** Construct the sequence. */
  public A169886() {
    super(0, n -> CarrylessDigitArithmetic.decimalPower(Z.valueOf(n), 4));
  }
}
