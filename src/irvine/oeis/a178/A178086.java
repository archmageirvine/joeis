package irvine.oeis.a178;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A178086 Triangle T(n,m) = - phi(n+1) + phi(m+1) + phi(n-m+1), 0&lt;=m&lt;=n, where phi = A000010 is Euler's totient.
 * @author Gregory Morse
 */
public class A178086 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A178086() {
    super(0, 0, 0, (n, m) -> Functions.PHI.z(Z.valueOf(n).add(1)).negate().add(Functions.PHI.z(Z.valueOf(m).add(1))).add(Functions.PHI.z(Z.valueOf(n).subtract(m).add(1))));
  }
}
