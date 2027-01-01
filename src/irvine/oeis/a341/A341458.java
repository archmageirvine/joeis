package irvine.oeis.a341;

import irvine.math.z.Z;
import irvine.oeis.a000.A000069;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A341458 Unique square array T(n, k) read by antidiagonals, n, k &gt; 0, such that A000069(T(n, k)) = A341288(A000069(n), A000069(k)).
 * @author Gregory Morse
 */
public class A341458 extends LambdaTriangle {

  private static final A000069 ODIOUS = new A000069();

  static Z product(final Z n, final Z k) {
    return A341288.product(ODIOUS.a(n), ODIOUS.a(k)).divide2().add(1);
  }

  /** Construct the sequence. */
  public A341458() {
    super(1, (n, k) -> product(Z.valueOf(n - k + 1), Z.valueOf(k + 1)));
  }
}
