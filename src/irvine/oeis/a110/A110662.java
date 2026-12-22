package irvine.oeis.a110;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A110662 Triangle read by rows: T(n,k) is the sum of the sums of divisors of k, k+1, ..., n (1 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A110662 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A110662() {
    super(1, 1, 1, (n, k) -> Integers.SINGLETON.sum(k, n, j -> Functions.SIGMA.z(1, Z.valueOf(j))));
  }
}
