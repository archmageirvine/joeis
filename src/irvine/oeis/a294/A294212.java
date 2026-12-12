package irvine.oeis.a294;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.EgfExponentialTransform;
import irvine.oeis.triangle.ExponentialSeriesArray;

/**
 * A294212 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where column k is the expansion of e.g.f.: exp(Product_{j=1..n} 1/(1-x^j) - 1).
 * @author Gregory Morse
 */
public class A294212 extends ExponentialSeriesArray {

  /** Construct the sequence. */
  public A294212() {
    super(0, 0, 0,
      k -> column(k));
  }

  private static Series<Q> column(final int k) {
    final Series<Q> product = Series.createProduct("1/(1-x^k)", 1, n -> Math.min(n, k));
    return Series.createEgf(new EgfExponentialTransform(new LambdaSequence(1, n -> product.coeff(n).multiply(Functions.FACTORIAL.z(n)).toZ())));
  }
}
