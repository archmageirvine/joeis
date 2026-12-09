package irvine.oeis.a341;

import irvine.math.z.Z;
import irvine.oeis.a005.A005940;
import irvine.oeis.a005.DoudnaTree;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A341511 Triangular array T(n,k) = A005940(1+A156552(n)+A156552(k)), read by rows, with n &gt;= 1, 1 &lt;= k &lt;= n.
 * n.
 * @author Gregory Morse
 */
public class A341511 extends LambdaTriangle {

  /** Construct the sequence. */
  public A341511() {
    this(new A005940());
  }

  private A341511(final A005940 doudna) {
    super(1, 1, 1, (n, k) -> doudna.a(DoudnaTree.rank(Z.valueOf(n)).add(DoudnaTree.rank(Z.valueOf(k))).add(1)));
  }
}
