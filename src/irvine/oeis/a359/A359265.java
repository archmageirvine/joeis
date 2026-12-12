package irvine.oeis.a359;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.InversePowerProduct;

/**
 * A359265 Product_{n&gt;=1} (1 + a(n) * x^n) = 1 + Sum_{n&gt;=1} n^3 * x^n.
 * @author Gregory Morse
 */
public class A359265 extends InversePowerProduct {

  /** Construct the sequence. */
  public A359265() {
    super(Series.create(new LambdaSequence(n -> n == 0 ? Z.ONE : Z.valueOf(n).pow(3))), false, (n, q) -> integer(q));
  }
}
