package irvine.oeis.a121;

import irvine.math.z.Z;
import irvine.oeis.a098.A098568;
import irvine.oeis.triangle.Inverse;
import irvine.oeis.triangle.Triangle;

/**
 * A121434 Matrix inverse of triangle A098568, where A098568(n, k) = C( (k+1)*(k+2)/2 + n-k-1, n-k) for n&gt;=k&gt;=0.
 * @author Gregory Morse
 */
public class A121434 extends Triangle {

  private final Inverse mInverse = new Inverse(0, new A098568());

  /** Construct the sequence. */
  public A121434() {
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return k == 0 ? (n == 0 ? Z.ONE : Z.ZERO) : mInverse.next();
  }
}
