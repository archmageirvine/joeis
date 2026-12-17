package irvine.oeis.a202;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A202287 Number of faces of dimension n in a tight triangulation of the manifold CP^2.
 * @author Georg Fischer
 */
public class A202287 extends FiniteSequence {

  /**
   * Construct the face vector from the Dehn-Sommerville relations.
   * @param m real dimension of the division algebra
   * @param link use the vertex link instead of the projective plane
   */
  protected A202287(final int m, final boolean link) {
    super(0, FINITE, new Z[0]);
    final int d = link ? 2 * m : 2 * m + 1;
    final int vertices = d + m + 2;
    final Z[] h = new Z[d + 1];
    // Neighborliness determines the first half. The Euler characteristic
    // exceeds that of a sphere by one for the plane and zero for the link.
    for (int j = 0; j <= m; ++j) {
      h[j] = Binomial.binomial(vertices - d + j - 1, j);
      h[d - j] = link ? h[j] : h[j].signedAdd((j & 1) == 0, Binomial.binomial(d, j));
    }
    for (int k = 1; k <= d; ++k) {
      Z sum = Z.ZERO;
      for (int j = 0; j <= k; ++j) {
        sum = sum.add(h[j].multiply(Binomial.binomial(d - j, k - j)));
      }
      add(sum);
    }
  }

  /** Construct the sequence. */
  public A202287() {
    this(2, false);
  }
}
