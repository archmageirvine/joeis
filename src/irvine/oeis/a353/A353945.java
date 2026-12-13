package irvine.oeis.a353;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.InversePowerProduct;

/**
 * A353945 Product_{n&gt;=1} 1 / (1 - a(n)*x^n) = 1 + Sum_{n&gt;=1} tau(n)*x^n, where tau = A000005.
 * @author Gregory Morse
 */
public class A353945 extends InversePowerProduct {

  /** Construct the sequence. */
  public A353945() {
    super(Series.create(new LambdaSequence(n -> n == 0 ? Z.ONE : Functions.SIGMA0.z(n))), true, (n, q) -> integer(q));
  }
}
