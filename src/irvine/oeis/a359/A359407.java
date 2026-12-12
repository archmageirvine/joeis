package irvine.oeis.a359;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.InversePowerProduct;

/**
 * A359407 Product_{n&gt;=1} (1 + a(n) * x^n) = 1 + Sum_{n&gt;=1} (n * (n + 1) / 2) * x^n.
 * @author Gregory Morse
 */
public class A359407 extends InversePowerProduct {

  /** Construct the sequence. */
  public A359407() {
    super(Series.create(new LambdaSequence(n -> n == 0 ? Z.ONE : Z.valueOf(n).multiply(n + 1).divide2())), false, (n, q) -> integer(q));
  }
}
