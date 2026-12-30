package irvine.oeis.a126;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A126178 Triangle read by rows: T(n,k) is number of hex trees with n edges and k vertices of outdegree 1 (0&lt;=k&lt;=n).
 * @author Gregory Morse
 */
public class A126178 extends LambdaTriangle {

  /** Construct the sequence. */
  public A126178() {
    super(0, (n, k) -> ((n - k) & 1) == 0
      ? Binomial.binomial(n, k).multiply(Functions.CATALAN.z((n - k) / 2)).multiply(Z.THREE.pow(k))
      : Z.ZERO);
  }
}
