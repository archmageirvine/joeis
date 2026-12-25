package irvine.oeis.a090;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A090623 Triangle of T(n,k) = [n/k] + [n/k^2] + [n/k^3] + [n/k^4] + ... for n, k &gt; 1.
 * @author Gregory Morse
 */
public class A090623 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A090623() {
    super(2, 2, 2, (n, k) -> new Q(Z.valueOf(n).subtract(Functions.DIGIT_SUM.z(k, Z.valueOf(n))), Z.valueOf(k).subtract(1)).toZ());
  }
}
