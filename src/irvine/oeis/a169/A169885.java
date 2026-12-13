package irvine.oeis.a169;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.base.CarrylessDigitArithmetic;

/**
 * A169885 Cubes (n * n * n) in carryless arithmetic mod 10.
 * @author Gregory Morse
 */
public class A169885 extends LambdaSequence {

  /** Construct the sequence. */
  public A169885() {
    super(0, n -> CarrylessDigitArithmetic.decimalPower(Z.valueOf(n), 3));
  }
}
