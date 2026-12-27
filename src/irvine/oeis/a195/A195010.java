package irvine.oeis.a195;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A195010 a(n) = (1/n) * [x^n] 1/(1 - n^2*x)^(1/n), where [x^n] F(x) denotes the coefficient of x^n in F(x).
 * @author Gregory Morse
 */
public class A195010 extends LambdaSequence {

  /** Construct the sequence. */
  public A195010() {
    super(1, n -> Integers.SINGLETON.product(1, n - 1, k -> Z.valueOf(n).multiply(1L + (long) n * k)).divide(Functions.FACTORIAL.z(n)));
  }
}
