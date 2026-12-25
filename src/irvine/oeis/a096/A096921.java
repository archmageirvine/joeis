package irvine.oeis.a096;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A096921 Triangle array of binomial coefficients.
 * @author Gregory Morse
 */
public class A096921 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A096921() {
    super(0, 0, 0, (n, k) -> Functions.BINOMIAL.z(new Q(Z.valueOf(n).add(k), 2).floor(), new Q(k, 2).floor()));
  }
}
