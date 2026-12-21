package irvine.oeis.a179;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A179457 Triangle read by rows: number of permutation trees of power n and width &lt;= k.
 * @author Gregory Morse
 */
public class A179457 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A179457() {
    super(1, 0, 1, (n, k) ->
      Integers.SINGLETON.sum(0, k, j -> Z.NEG_ONE.pow(j).multiply(Z.valueOf(k).subtract(j)
        .pow(Z.valueOf(n).add(1))).multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(1), Z.valueOf(j)))));
  }
}
