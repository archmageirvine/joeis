package irvine.oeis.a161;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A161352 a(n) = n + R(n) + digsum(n) + product of the digits of n.
 * @author Gregory Morse
 */
public class A161352 extends LambdaSequence {

  /** Construct the sequence. */
  public A161352() {
    super(0, n -> Z.valueOf(n).add(Functions.REVERSE.z(n)).add(Functions.DIGIT_SUM.z(n)).add(Functions.DIGIT_PRODUCT.z(n)));
  }
}
