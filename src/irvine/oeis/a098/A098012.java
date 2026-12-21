package irvine.oeis.a098;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A098012 Triangle read by rows in which the k-th term in row n (n &gt;= 1, k = 1..n) is Product_{i=0..k-1} prime(n-i).
 * @author Gregory Morse
 */
public class A098012 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A098012() {
    super(1, 1, 1, (n, k) ->
      Integers.SINGLETON.product(0, Z.valueOf(k).subtract(1).longValueExact(),
        i -> Functions.PRIME.z(Z.valueOf(n).subtract(i))));
  }
}
