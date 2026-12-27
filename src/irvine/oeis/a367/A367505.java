package irvine.oeis.a367;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A367505 Triangle read by rows: row n gives the h-vector of the n-th halohedron.
 * @author Gregory Morse
 */
public class A367505 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A367505() {
    super(0, 0, 0, (n, k) -> n == 0 ? Z.ONE
      : Functions.BINOMIAL.z(Z.valueOf(n).subtract(1), Z.valueOf(n).subtract(k))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(n).subtract(k)))
        .add(Functions.BINOMIAL.z(Z.valueOf(n).subtract(1), Z.valueOf(n).subtract(k).subtract(1)).square()));
  }
}
