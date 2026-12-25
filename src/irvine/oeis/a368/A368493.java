package irvine.oeis.a368;

import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A368493 T(n,m) is the number of m-dimensional isotropic subspaces of a 2n-dimensional symplectic space over Z/2, n &gt;= 0 and 0 &lt;= m &lt;= n.
 * @author Gregory Morse
 */
public class A368493 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A368493() {
    super(0, 0, 0, (n, m) -> Rationals.SINGLETON.product(Z.valueOf(n).subtract(m).add(1).longValueExact(), n, i -> new Q(Z.TWO).pow(Z.TWO.multiply(i).longValueExact()).subtract(1)).divide(Integers.SINGLETON.product(1, m, i -> Z.ONE.shiftLeft(i).subtract(1))).toZ());
  }
}
