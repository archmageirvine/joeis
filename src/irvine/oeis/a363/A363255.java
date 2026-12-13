package irvine.oeis.a363;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.InversePowerProduct;

/**
 * A363255 Product_{n&gt;=1} 1 / (1 - a(n)*x^n) = 1 + 1!!*x + 3!!*x^2 + 5!!*x^3 + 7!!*x^4 + ...
 * @author Gregory Morse
 */
public class A363255 extends InversePowerProduct {

  /** Construct the sequence. */
  public A363255() {
    super(Series.create(new LambdaSequence(n -> n == 0 ? Z.ONE : Functions.MULTIFACTORIAL.z(2, 2 * n - 1))), true, (n, q) -> integer(q));
  }
}
