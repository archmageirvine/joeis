package irvine.oeis.a291;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.EgfExponentialTransform;
import irvine.oeis.triangle.ExponentialSeriesArray;

/**
 * A291709 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of e.g.f.: exp(Sum_{j&gt;=1} (-1)^(j-1)*binomial(-k,j-1)*x^j/j).
 * @author Gregory Morse
 */
public class A291709 extends ExponentialSeriesArray {

  /** Construct the sequence. */
  public A291709() {
    super(0, 0, 0,
      k -> Series.createEgf(new EgfExponentialTransform(new LambdaSequence(1, n -> n == 1 ? Z.ONE : Functions.FACTORIAL.z(n - 1).multiply(Binomial.binomial(k + n - 2, n - 1))))));
  }
}
