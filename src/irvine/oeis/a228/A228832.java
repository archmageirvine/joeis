package irvine.oeis.a228;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A228832 Triangle defined by T(n,k) = binomial(n*k, k^2), for n&gt;=0, k=0..n, as read by rows.
 * @author Gregory Morse
 */
public class A228832 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A228832() {
    super(0, 0, 0, (n, k) -> Functions.BINOMIAL.z(Z.valueOf(n).multiply(k), Z.valueOf(k).square()));
  }
}
