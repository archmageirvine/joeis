package irvine.oeis.a249;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a005.A005117;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A249327 Rectangular array T(n,k) = f(n)*k^2, where f = A005117 (squarefree numbers); n, k &gt;= 1; read by antidiagonals.
 * @author Gregory Morse
 */
public class A249327 extends BaseTriangle {

  private final DirectSequence mSquarefree = DirectSequence.create(1, new A005117());

  /** Construct the sequence. */
  public A249327() {
    super(1, 1, 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return mSquarefree.a(k).multiply(Z.valueOf(n - k + 1).square());
  }
}
