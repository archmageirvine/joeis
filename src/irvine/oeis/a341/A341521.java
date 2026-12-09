package irvine.oeis.a341;

import irvine.oeis.a005.A005940;
import irvine.oeis.a005.DoudnaTree;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A341521 Triangular array T(n,k) = A156552(A005940(1+n)*A005940(1+k)), read by rows, with n &gt;= 0, 0 &lt;= k &lt;= n.
 * &lt;= n.
 * @author Gregory Morse
 */
public class A341521 extends LambdaTriangle {

  /** Construct the sequence. */
  public A341521() {
    this(new A005940());
  }

  private A341521(final A005940 doudna) {
    super(0, 0, 0, (n, k) -> DoudnaTree.rank(doudna.a(n + 1L).multiply(doudna.a(k + 1L))));
  }
}
