package irvine.oeis.a219;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A219374 Triangle of F(n,r) of r-geometric numbers, 1 &lt;= r &lt;= n.
 * @author Gregory Morse
 */
public class A219374 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A219374() {
    super(1, 1, 1, (n, r) -> Rationals.SINGLETON.sum(r, n, k -> new Q(Functions.FACTORIAL.z(k)).multiply(Rationals.SINGLETON.sum(0, Z.valueOf(k).subtract(r).longValueExact(), i -> new Q(Z.NEG_ONE.pow(Z.valueOf(i).add(k).add(r))).multiply(new Q(Z.valueOf(i).add(r)).pow(Z.valueOf(n).subtract(r).longValueExact())).divide(Functions.FACTORIAL.z(i).multiply(Functions.FACTORIAL.z(Z.valueOf(k).subtract(i).subtract(r))))))).toZ());
  }
}
