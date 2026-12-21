package irvine.oeis.a246;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A246118 T(n,k), for n,k &gt;= 1, is the number of partitions of the set [n] into k blocks, where, if the blocks are arranged in order of their minimal element, the odd-indexed blocks are all singletons.
 * @author Gregory Morse
 */
public class A246118 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A246118() {
    super(1, 1, 1, (n, k) ->
      Integers.SINGLETON.sum(0, Z.valueOf(n).subtract(1).longValueExact(),
        j -> Functions.STIRLING2.z(Z.valueOf(j), new Q(k, 2).floor())
        .multiply(Functions.STIRLING2.z(Z.valueOf(n).subtract(j).subtract(1), new Q(Z.valueOf(k)
        .subtract(1), 2).floor()))));
  }
}
