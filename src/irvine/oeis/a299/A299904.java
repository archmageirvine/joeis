package irvine.oeis.a299;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A299904 Array read by antidiagonals: T(n,k) = number of n X k lonesum decomposable (0,1) matrices of decomposition order 1.
 * @author Gregory Morse
 */
public class A299904 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A299904() {
    super(0, 0, 0, 1, (n, k) ->
      Integers.SINGLETON.sum(1, Z.valueOf(k).min(Z.valueOf(n)).longValueExact(),
        j -> Functions.FACTORIAL.z(j).square().multiply(Functions.STIRLING2.z(Z.valueOf(k).add(1),
        Z.valueOf(j).add(1))).multiply(Functions.STIRLING2.z(Z.valueOf(n).add(1), Z.valueOf(j).add(1)))));
  }
}
