package irvine.oeis.a208;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;
import irvine.oeis.triangle.LabeledBlockProfiles;

/**
 * A208437 Triangular array read by rows: T(n,k) is the number of set partitions of {1,2,...,n} that have exactly k distinct block sizes.
 * @author Gregory Morse
 */
public class A208437 extends BaseTriangle {

  private final LabeledBlockProfiles mCounts = new LabeledBlockProfiles(LabeledBlockProfiles.Mode.VARIETY);

  /** Construct the sequence. */
  public A208437() {
    super(1, 1, 1, n -> (Functions.SQRT.i(8L * (n + 1) + 1) - 1) / 2);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return mCounts.count(n, k, n);
  }
}
