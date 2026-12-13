package irvine.oeis.a187;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A187730 Greatest common divisor of Carmichael lambda(n) and n - 1.
 * @author Gregory Morse
 */
public class A187730 extends LambdaSequence {

  /** Construct the sequence. */
  public A187730() {
    super(1, n -> Functions.CARMICHAEL_LAMBDA.z(n).gcd(Z.valueOf(n - 1)));
  }
}
