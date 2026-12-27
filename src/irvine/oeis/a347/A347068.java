package irvine.oeis.a347;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A347068 Rectangular array (T(n,k)), by downward antidiagonals: T(n,k) = position of k in the ordering of {h*r^m, r = 1/(golden ratio), h &gt;= 1, 0 &lt;= m &lt;= n}.
 * @author Gregory Morse
 */
public class A347068 extends LambdaTriangle {

  protected A347068(final CR ratio) {
    // The positions count all the points of each progression up to k.
    super(1, 1, 1, (n, j) -> {
      final int k = n + 1 - j;
      Z sum = Z.valueOf(k);
      CR t = CR.valueOf(k);
      for (int i = 0; i < j; ++i) {
        t = t.multiply(ratio);
        sum = sum.add(t.floor());
      }
      return sum;
    });
  }

  /** Construct the sequence. */
  public A347068() {
    this(CR.PHI);
  }
}
