package irvine.oeis.a249;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.ColexPartitionTriangle;

/**
 * A249619 Triangle T(m,n) = number of permutations of a multiset with m elements and signature corresponding to n-th integer partition (A194602).
 * @author Gregory Morse
 */
public class A249619 extends ColexPartitionTriangle {

  /** Construct the sequence. */
  public A249619() {
    super(0, 0, false);
  }

  @Override
  protected Z compute(final int n, final int[] p) {
    Z res = Functions.FACTORIAL.z(n);
    for (final int k : p) {
      res = res.divide(Functions.FACTORIAL.z(k));
    }
    return res;
  }
}
