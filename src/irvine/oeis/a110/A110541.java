package irvine.oeis.a110;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A110541 A number triangle of sums of binomial products.
 * @author Gregory Morse
 */
public class A110541 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A110541() {
    super(0, 0, 0, (n, k) ->
      Integers.SINGLETON.sum(0, Z.valueOf(n).subtract(k).longValueExact(),
        j -> Functions.BINOMIAL.z(Z.valueOf(k).subtract(1).multiply(Z.valueOf(n).subtract(k))
        .subtract(Z.valueOf(k).subtract(2).multiply(j)), Z.valueOf(j))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(j), Z.valueOf(n).subtract(k).subtract(j)))));
  }
}
