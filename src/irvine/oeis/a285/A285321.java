package irvine.oeis.a285;

import irvine.math.z.Z;
import irvine.oeis.a019.A019565;
import irvine.oeis.a065.A065642;
import irvine.oeis.triangle.Triangle;

/**
 * A285321 Square array A(1,k) = A019565(k), A(n,k) = A065642(A(n-1,k)), read by descending antidiagonals.
 * @author Gregory Morse
 */
public class A285321 extends Triangle {

  private final A019565 mSquarefree = new A019565();
  private final A065642 mSuccessor = new A065642();

  /** Construct the sequence. */
  public A285321() {
    super(2L);
    setOffset(1);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return k == 0 ? mSquarefree.a(n + 1) : mSuccessor.a(get(n - 1, k - 1));
  }
}
