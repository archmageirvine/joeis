package irvine.oeis.a343;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A343510 Square array T(n,k), n &gt;= 1, k &gt;= 1, read by antidiagonals, where T(n,k) = Sum_{j=1..n} gcd(j, n)^k.
 * @author Gregory Morse
 */
public class A343510 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A343510() {
    super(1, 1, 1, -1, (n, k) -> Integers.SINGLETON.sum(1, n, j -> Functions.GCD.z(Z.valueOf(j), Z.valueOf(n)).pow(k)));
  }
}
