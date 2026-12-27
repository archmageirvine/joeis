package irvine.oeis.a318;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A318397 Triangle read by rows: T(n,k) = binomial(n,k)^2 * binomial(2*(n-k), n-k).
 * @author Gregory Morse
 */
public class A318397 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A318397() {
    super(0, 0, 0, (n, k) -> Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).square().multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(k).multiply(2), Z.valueOf(n).subtract(k))));
  }
}
