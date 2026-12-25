package irvine.oeis.a344;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A344115 Triangle read by rows: T(n,k) is the number of relations from an n-element set to a k-element set that are not one-to-one functions.
 * @author Gregory Morse
 */
public class A344115 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A344115() {
    super(1, 1, 1, (k, n) -> new Q(Z.TWO.pow(Z.valueOf(n).multiply(k))).subtract(new Q(Functions.FACTORIAL.z(k), Functions.FACTORIAL.z(Z.valueOf(k).subtract(n)))).toZ());
  }
}
