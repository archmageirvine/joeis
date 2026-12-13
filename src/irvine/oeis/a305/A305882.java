package irvine.oeis.a305;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.InversePowerProduct;

/**
 * A305882 -1 + Product_{n&gt;=1} 1/(1 + a(n)*x^n) = g.f. of A000040 (prime numbers).
 * @author Gregory Morse
 */
public class A305882 extends InversePowerProduct {

  /** Construct the sequence. */
  public A305882() {
    super(Series.create(new LambdaSequence(n -> n == 0 ? Z.ONE : Functions.PRIME.z(n))), true, (n, q) -> integer(q.negate()));
  }
}
