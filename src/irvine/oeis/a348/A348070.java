package irvine.oeis.a348;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.ComponentSizeTriangle;

/**
 * A348070 Triangular array read by rows: T(n,k) is the number of undirected 2-regular labeled graphs whose largest connected component has exactly k nodes; n &gt;= 1, 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A348070 extends ComponentSizeTriangle {

  /** Construct the sequence. */
  public A348070() {
    super(k -> k < 3 ? Z.ZERO : Functions.FACTORIAL.z(k - 1).divide2(), true);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return super.triangleElement(n, k).subtract(super.triangleElement(n, k - 1));
  }
}
