package irvine.oeis.a146;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A146985 Triangle T(n,m) = f(n-m)*f(n), where f(n) = A008578(n+1).
 * @author Gregory Morse
 */
public class A146985 extends LambdaTriangle {

  /** Construct the sequence. */
  public A146985() {
    super(0, 0, 0, (n, k) -> (n.equals(k) ? Z.ONE : Functions.PRIME.z(n - k)).multiply(k == 0 ? Z.ONE : Functions.PRIME.z(k)));
  }
}
