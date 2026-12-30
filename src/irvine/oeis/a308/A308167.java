package irvine.oeis.a308;

import irvine.math.z.Z;
import irvine.oeis.TrianglePerimeterSum;

/**
 * A308167 Number of integer-sided triangles with perimeter n and sides a, b, and c such that a &lt;= b &lt;= c and a|b.
 * @author Gregory Morse
 */
public class A308167 extends TrianglePerimeterSum {

  @Override
  protected Z weight(final long a, final long b, final long c) {
    return b % a == 0 ? Z.ONE : Z.ZERO;
  }
}
