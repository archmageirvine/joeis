package irvine.oeis.a353;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.InversePowerProduct;

/**
 * A353606 Product_{n&gt;=1} (1 + a(n)*x^n) = 1 + x + Sum_{n&gt;=2} prime(n-1)*x^n.
 * @author Gregory Morse
 */
public class A353606 extends InversePowerProduct {

  /** Construct the sequence. */
  public A353606() {
    super(Series.create(new LambdaSequence(n -> n == 0 ? Z.ONE : n == 1 ? Z.ONE : Functions.PRIME.z(n - 1))), false, (n, q) -> integer(q));
  }
}
