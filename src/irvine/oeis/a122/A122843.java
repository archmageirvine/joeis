package irvine.oeis.a122;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A122843 Triangle read by rows: T(n,k) = the number of ascending runs of length k in the permutations of [n] for k &lt;= n.
 * @author Gregory Morse
 */
public class A122843 extends BaseTriangle {

  /** Construct the sequence. */
  public A122843() {
    super(1, 1, 1);
  }

  private Z blocks(final int n, final int k) {
    return k > n ? Z.ZERO : Functions.FACTORIAL.z(n).divide(Functions.FACTORIAL.z(k)).multiply(n - k + 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    // Exclude increasing blocks extendible to the left or right.
    return blocks(n, k).subtract(blocks(n, k + 1).multiply2()).add(blocks(n, k + 2));
  }
}
