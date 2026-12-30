package irvine.oeis.a112;

import irvine.math.z.Z;
import irvine.oeis.a047.A047970;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A112508 Counts the objects described in A047969 and A089246 when grouped by minimum part. (Row sums give A047970).
 * @author Gregory Morse
 */
public class A112508 extends BaseTriangle {

  private final MemorySequence mTotals = MemorySequence.cachedSequence(new A047970());

  /** Construct the sequence. */
  public A112508() {
    super(1, 0, 0);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    // Subtract the same constant from every part to reduce the minimum to 1.
    return k == 0 ? Z.ONE : mTotals.a(k).subtract(mTotals.a(k - 1));
  }
}
