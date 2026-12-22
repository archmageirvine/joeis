package irvine.oeis.a317;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A317023 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by ascending antidiagonals, where the sequence of row n is the expansion of (1-x^(n+1))/((1-x)^(n+1)).
 * @author Gregory Morse
 */
public class A317023 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A317023() {
    super(0, 0, 0, 1, (n, k) ->
      Binomial.binomial((long) n + k, k).subtract(k > n ? Binomial.binomial(k - 1L, n) : Z.ZERO));
  }
}
