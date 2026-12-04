package irvine.oeis.a270;

import irvine.math.z.Z;
import irvine.oeis.SetPartitionBlockSizeSequence;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A270702 Total sum T(n,k) of the sizes of all blocks with minimal element k in all set partitions of {1,2,...,n}; triangle T(n,k), n&gt;=1, 1&lt;=k&lt;=n, read by rows.
 * triangle T(n,k), n&gt;=1, 1&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A270702 extends BaseTriangle {

  /** Construct the sequence. */
  public A270702() {
    super(1, 1, 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return SetPartitionBlockSizeSequence.sizeSum(n, n + 1 - k);
  }
}
