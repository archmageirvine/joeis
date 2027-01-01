package irvine.oeis.a365;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A365762 Greatest common divisor of n and the product of its digits.
 * @author Gregory Morse
 */
public class A365762 extends LambdaSequence {

  /** Construct the sequence. */
  public A365762() {
    super(1, n -> Z.valueOf(n).gcd(Functions.DIGIT_PRODUCT.z(n)));
  }
}
