package irvine.oeis.a368;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A368759 Square array T(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where T(n,k) = n! * (1 + Sum_{j=0..n} j^k/j!).
 * @author Gregory Morse
 */
public class A368759 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A368759() {
    super(0, 0, 0, -1, (n, k) -> new Q(Functions.FACTORIAL.z(n)).multiply(new Q(Z.valueOf(1)).add(Rationals.SINGLETON.sum(0, n, j -> new Q(Z.valueOf(j).pow(k), Functions.FACTORIAL.z(j))))).toZ());
  }
}
