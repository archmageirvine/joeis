package irvine.oeis.a368;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A368487 Square array T(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where T(n,k) = Sum_{j=0..n} k^j * binomial(j+k-1,j).
 * @author Gregory Morse
 */
public class A368487 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A368487() {
    super(0, 0, 0, -1, (n, k) -> Integers.SINGLETON.sum(0, n, j -> Z.valueOf(k).pow(j).multiply(Functions.BINOMIAL.z(Z.valueOf(j).add(k).subtract(1), Z.valueOf(j)))));
  }
}
