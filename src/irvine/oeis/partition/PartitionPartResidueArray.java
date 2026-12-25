package irvine.oeis.partition;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * Weighted counts of partition parts in each residue class.
 * @author Gregory Morse
 */
public class PartitionPartResidueArray extends BaseTriangle {

  private final int mModulus;

  /**
   * Count partition parts by a specified modulus.
   * @param modulus modulus for the columns
   */
  protected PartitionPartResidueArray(final int modulus) {
    super(1, 1, 0, n -> modulus);
    mModulus = modulus;
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    Z result = Z.ZERO;
    for (int j = k == 0 ? mModulus : k; j <= n; j += mModulus) {
      for (int remaining = n - j; remaining >= 0; remaining -= j) {
        result = result.add(Functions.PARTITIONS.z(remaining));
      }
    }
    return result;
  }
}
