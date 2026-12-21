package irvine.oeis.a356;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A356718 T(n,k) is the total number of prime factors, counted with multiplicity, of k!*(n-k)!, for 0 &lt;= k &lt;= n. Triangle read by rows.
 * @author Gregory Morse
 */
public class A356718 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A356718() {
    super(0, 0, 0, (n, k) ->
      Functions.BIG_OMEGA.z(Functions.FACTORIAL.z(k).multiply(Functions.FACTORIAL.z(Z.valueOf(n)
        .subtract(k)))));
  }
}
