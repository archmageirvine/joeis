package irvine.oeis.a194;

import irvine.math.z.Z;
import irvine.oeis.triangle.ColexPartitionTriangle;

/**
 * A194602 Integer partitions interpreted as binary numbers.
 * @author Gregory Morse
 */
public class A194602 extends ColexPartitionTriangle {

  /** Construct the sequence. */
  public A194602() {
    super(0, 1, true);
  }

  @Override
  protected Z compute(final int n, final int[] p) {
    Z code = Z.ZERO;
    for (int k = p.length - 1; k >= 0; --k) {
      code = code.shiftLeft(p[k]).add(Z.ONE.shiftLeft(p[k] - 1).subtract(1));
    }
    return code;
  }
}
