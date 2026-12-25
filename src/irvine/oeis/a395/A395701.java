package irvine.oeis.a395;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A395701 Triangle read by rows: T(n, k) = binomial(n, k) * k^k.
 * @author Gregory Morse
 */
public class A395701 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A395701() {
    super(0, 0, 0, (n, k) -> Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).multiply(Z.valueOf(k).pow(k)));
  }
}
