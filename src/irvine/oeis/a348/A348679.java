package irvine.oeis.a348;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.a347.A347928;
import irvine.oeis.triangle.RationalTriangle;

/**
 * A348679 Triangle read by rows, T(n, k) = numerator([x^k] M(n, x)) where M(n,x) are the Mandelbrot-Larsen polynomials defined in A347928.
 * @author Gregory Morse
 */
public class A348679 extends RationalTriangle {

  private final A347928 mScaled = new A347928();

  @Override
  protected Q compute(final int n, final int k) {
    return n == 0 ? Q.ZERO : new Q(mScaled.a(n, k), Z.ONE.shiftLeft(2L * n - 1));
  }

  /** Construct the sequence. */
  public A348679() {
    super(0);
  }
}
