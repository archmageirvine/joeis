package irvine.oeis.a294;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.EgfExponentialTransform;
import irvine.oeis.triangle.ExponentialSeriesArray;

/**
 * A294289
 * @author Gregory Morse
 */
public class A294289 extends ExponentialSeriesArray {

  /** Construct the sequence. */
  public A294289() {
    super(0, 0, 0,
      k -> column(k));
  }

  private static Series<Q> column(final int k) {
    final Series<Q> product = Series.createProduct("1/(1+x^k)", 1, n -> Math.min(n, k));
    return Series.createEgf(new EgfExponentialTransform(new LambdaSequence(1, n -> product.coeff(n).multiply(Functions.FACTORIAL.z(n)).toZ())));
  }
}
