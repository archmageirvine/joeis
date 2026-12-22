package irvine.oeis.a209;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A209437 Table of T(m,n), read by antidiagonals, is the number of subsets of {1,...,n} which contain two elements whose difference is m.
 * @author Gregory Morse
 */
public class A209437 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A209437() {
    super(1, 1, 2, 1, (n, k) ->
      Z.ONE.shiftLeft(k).subtract(Integers.SINGLETON.product(0, Z.valueOf(n).subtract(1).longValueExact(),
        i -> Functions.FIBONACCI.z(new Q(Z.valueOf(k).add(i), n).add(2).floor()))));
  }
}
