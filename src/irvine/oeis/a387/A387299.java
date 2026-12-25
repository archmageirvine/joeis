package irvine.oeis.a387;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A387299 Array read by downward antidiagonals: T(n,k) is the number of partitions of [n], n &gt;= 1, k &gt;= 1, into sets labeled with positive integers, such that the labels sum to k.
 * @author Gregory Morse
 */
public class A387299 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A387299() {
    super(1, 1, 1, -1, (n, k) -> Integers.SINGLETON.sum(0, k, j -> Functions.BINOMIAL.z(Z.valueOf(k).subtract(1), Z.valueOf(j).subtract(1)).multiply(Functions.STIRLING2.z(Z.valueOf(n), Z.valueOf(j)))));
  }
}
