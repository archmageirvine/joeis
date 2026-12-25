package irvine.oeis.a334;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A334156 Triangle read by rows: T(n,m) is the number of length n decorated permutations avoiding the word 0^m = 0...0 of m 0's, where 1 &lt;= m &lt;= n.
 * @author Gregory Morse
 */
public class A334156 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A334156() {
    super(1, 1, 1, (n, m) -> Rationals.SINGLETON.sum(0, Z.valueOf(m).subtract(1).longValueExact(), j -> new Q(Functions.FACTORIAL.z(n), Functions.FACTORIAL.z(j))).toZ());
  }
}
