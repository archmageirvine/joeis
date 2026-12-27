package irvine.oeis.a123;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A123163 Triangle T(n, k) = binomial((n-k)^2, k^2) read by rows.
 * @author Gregory Morse
 */
public class A123163 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A123163() {
    super(0, 0, 0, (n, k) -> Functions.BINOMIAL.z(Z.valueOf(n).subtract(k).square(), Z.valueOf(k).square()));
  }
}
