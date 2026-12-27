package irvine.oeis.a226;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A226234 Triangle defined by T(n,k) = binomial(n^2, k^2), for n&gt;=0, k=0..n, as read by rows.
 * @author Gregory Morse
 */
public class A226234 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A226234() {
    super(0, 0, 0, (n, k) -> Functions.BINOMIAL.z(Z.valueOf(n).square(), Z.valueOf(k).square()));
  }
}
