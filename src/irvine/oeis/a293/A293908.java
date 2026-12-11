package irvine.oeis.a293;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.EgfExponentialTransform;
import irvine.oeis.triangle.ExponentialSeriesArray;

/**
 * A293908 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of e.g.f.: exp(Sum_{j&gt;=1} j^(k-1)*A000009(j)*x^j).
 * @author Gregory Morse
 */
public class A293908 extends ExponentialSeriesArray {

  /** Construct the sequence. */
  public A293908() {
    super(0, 0, 0,
      k -> Series.createEgf(new EgfExponentialTransform(new LambdaSequence(1, n -> {
        final Z w = k == 0 ? Functions.FACTORIAL.z(n - 1) : Functions.FACTORIAL.z(n).multiply(Z.valueOf(n).pow(k - 1));
        return w.multiply(Functions.DISTINCT_PARTITIONS.z(n));
      }))));
  }
}
