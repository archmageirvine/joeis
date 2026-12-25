package irvine.oeis.a285;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A285268 Triangle read by rows: T(m,n) = Sum_{i=1..n} P(m,i) where P(m,n) = m!/(m-n)! is the number of permutations of m items taken n at a time, for 1 &lt;= n &lt;= m.
 * @author Gregory Morse
 */
public class A285268 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A285268() {
    super(1, 1, 1, (m, n) -> Rationals.SINGLETON.sum(1, n, i -> new Q(Functions.FACTORIAL.z(m), Functions.FACTORIAL.z(Z.valueOf(m).subtract(i)))).toZ());
  }
}
