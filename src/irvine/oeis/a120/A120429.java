package irvine.oeis.a120;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A120429 Triangle read by rows: T(n,k) is the number of ternary trees with n edges and having k leaves (i.e., vertices of degree 0; n&gt;=0, k&gt;=1). A ternary tree is a rooted tree in which each vertex has at most three children and each child of a vertex is designated as its left or middle or right child.
 * @author Gregory Morse
 */
public class A120429 extends BaseTriangle {
  /** Construct the sequence. */
  public A120429() {
    super(0, 0, 1, n -> n + 1 - (n + 2) / 3);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    final int v = n + 1;
    Z total = Z.ZERO;
    for (int t = 0; t <= (k - 1) / 2; ++t) {
      final int d = k - 1 - 2 * t;
      final int u = v - k - t - d;
      if (u >= 0) {
        total = total.add(Binomial.binomial(v, k).multiply(Binomial.binomial(v - k, t))
          .multiply(Binomial.binomial(v - k - t, d)).multiply(Z.THREE.pow(u + d)));
      }
    }
    return total.divide(v);
  }
}
