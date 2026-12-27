package irvine.oeis.a342;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A342307 Table read by ascending antidiagonals: T(n, k) is the maximum number of quasi k-gons that are not k-gons in a finite projective plane of order n, with k &gt;= 3.
 * @author Gregory Morse
 */
public class A342307 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A342307() {
    super(2, 2, 3, 1, (n, k) ->
      Functions.FACTORIAL.z(k).multiply(Functions.BINOMIAL.z(Z.valueOf(k).subtract(1), Z.TWO))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n).square().add(n).add(1), Z.valueOf(k).subtract(1)))
        .multiply(Z.valueOf(n).subtract(1)));
  }
}
