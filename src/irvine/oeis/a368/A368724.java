package irvine.oeis.a368;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A368724 Square array T(n,k), n&gt;=0, k&gt;=0, read by antidiagonals, where T(n,k) = n! * Sum_{j=0..n} (-1)^(n-j) * j^k/j!.
 * @author Gregory Morse
 */
public class A368724 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A368724() {
    super(0, 0, 0, -1, (n, k) -> new Q(Functions.FACTORIAL.z(n)).multiply(Rationals.SINGLETON.sum(0, n, j -> new Q(Z.NEG_ONE.pow(Z.valueOf(n).subtract(j)).multiply(Z.valueOf(j).pow(k)), Functions.FACTORIAL.z(j)))).toZ());
  }
}
