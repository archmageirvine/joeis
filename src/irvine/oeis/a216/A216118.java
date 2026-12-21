package irvine.oeis.a216;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A216118 Triangle read by rows: T(n,k) is the number of stretching pairs in all permutations in S_{n,k} (=set of permutations in S_n with k cycles) (n &gt;= 3; 1 &lt;= k &lt;= n-2).
 * @author Gregory Morse
 */
public class A216118 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A216118() {
    super(3, 3, 1, (n, k) ->
      Functions.BINOMIAL.z(Z.valueOf(n), Z.FOUR).multiply(Functions.STIRLING1.z(Z.valueOf(n).subtract(2),
        Z.valueOf(k)).abs()));
  }
}
