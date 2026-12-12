package irvine.oeis.a353;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.InversePowerProduct;

/**
 * A353948 Product_{n&gt;=1} 1 / (1 - a(n)*x^n) = 1 + Sum_{n&gt;=1} phi(n)*x^n, where phi = A000010.
 * @author Gregory Morse
 */
public class A353948 extends InversePowerProduct {

  /** Construct the sequence. */
  public A353948() {
    super(Series.create(new LambdaSequence(n -> n == 0 ? Z.ONE : Functions.PHI.z(n))), true, (n, q) -> integer(q));
  }
}
