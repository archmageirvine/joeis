package irvine.oeis.a264;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A264437 a(n) = Bernoulli(n, 1)*Pochhammer(n+1, n).
 * @author Gregory Morse
 */
public class A264437 extends LambdaSequence {

  /** Construct the sequence. */
  public A264437() {
    super(0, n -> n == 1 ? Z.ONE : Functions.BERNOULLI.q(n).multiply(Functions.RISING_FACTORIAL.z(n + 1, n)).toZ());
  }
}
