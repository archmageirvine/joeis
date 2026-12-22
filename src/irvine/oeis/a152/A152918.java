package irvine.oeis.a152;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A152918 Triangle read by rows based on the Stirling numbers S1: t(n,m)=Sum[(-1)^(n + 1)* StirlingS1[n, j]*(k + 1 - j)^(n - 1), {j, 0, k + 1}].
 * @author Gregory Morse
 */
public class A152918 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A152918() {
    super(2, 2, 1, (n, k) ->
      Integers.SINGLETON.sum(0, Z.valueOf(k).add(1).longValueExact(), j -> Z.NEG_ONE.pow(Z.valueOf(n)
        .add(1)).multiply(Functions.STIRLING1.z(Z.valueOf(n), Z.valueOf(j))).multiply(Z.valueOf(k).add(1)
        .subtract(j).pow(Z.valueOf(n).subtract(1)))));
  }
}
