package irvine.oeis.a097;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A097905 Triangle where T(n,m) = largest divisor of n! coprime to m.
 * @author Gregory Morse
 */
public class A097905 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A097905() {
    super(1, 1, 1, (n, k) -> new Q(Z.valueOf(k).pow(n), Functions.FACTORIAL.z(n)).den());
  }
}
