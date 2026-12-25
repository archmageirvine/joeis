package irvine.oeis.a140;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A140805 Triangle T(n, k) read by rows T(n,k) = binomial(n, k)^binomial(n, k).
 * @author Gregory Morse
 */
public class A140805 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A140805() {
    super(1, 0, 0, (n, k) -> new Q(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k))).pow(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).longValueExact()).toZ());
  }
}
