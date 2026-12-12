package irvine.oeis.a353;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.InversePowerProduct;

/**
 * A353926 Product_{n&gt;=1} (1 + a(n)*x^n) = 1 + Sum_{n&gt;=1} mu(n)*x^n, where mu = A008683.
 * @author Gregory Morse
 */
public class A353926 extends InversePowerProduct {

  /** Construct the sequence. */
  public A353926() {
    super(Series.create(new LambdaSequence(n -> n == 0 ? Z.ONE : Functions.MOBIUS.z(n))), false, (n, q) -> integer(q));
  }
}
