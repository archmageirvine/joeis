package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A403626 Greatest common divisor of the exponents of the highest powers of 2 and 3 dividing k.
 * @author Gregory Morse
 */
public class A403626 extends LambdaSequence {

  /** Construct the sequence. */
  public A403626() {
    super(1, n ->
      Functions.GCD.z(Functions.VALUATION.z(Z.valueOf(n), Z.TWO), Functions.VALUATION.z(Z.valueOf(n),
        Z.THREE)));
  }
}
