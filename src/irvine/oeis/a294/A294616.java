package irvine.oeis.a294;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.EgfExponentialTransform;
import irvine.oeis.triangle.ExponentialSeriesArray;

/**
 * A294616 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of e.g.f.: Product_{j&gt;0} (1-j^k*x^j)^(1/j).
 * @author Gregory Morse
 */
public class A294616 extends ExponentialSeriesArray {

  /** Construct the sequence. */
  public A294616() {
    super(0, 0, 0,
      k -> Series.createEgf(new EgfExponentialTransform(new LambdaSequence(1, n -> {
        final Z sum = Integers.SINGLETON.sum(1, n, d -> n % d == 0 ? Z.valueOf(d).pow(k * (n / d)) : Z.ZERO);
        return Functions.FACTORIAL.z(n - 1).multiply(sum).negate();
      }))));
  }
}
