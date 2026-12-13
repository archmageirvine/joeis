package irvine.oeis.a353;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.InversePowerProduct;

/**
 * A353950 Product_{n&gt;=1} 1 / (1 - a(n)*x^n) = 1 + Sum_{n&gt;=1} prime(n+1)*x^n.
 * @author Gregory Morse
 */
public class A353950 extends InversePowerProduct {

  /** Construct the sequence. */
  public A353950() {
    super(Series.create(new LambdaSequence(n -> n == 0 ? Z.ONE : Functions.PRIME.z(n + 1))), true, (n, q) -> integer(q));
  }
}
