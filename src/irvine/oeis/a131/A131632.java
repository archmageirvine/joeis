package irvine.oeis.a131;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;
import irvine.oeis.triangle.LabeledBlockProfiles;

/**
 * A131632 Triangle T(n,k) read by rows = number of partitions of n-set into k blocks with distinct sizes, k = 1..A003056(n).
 * @author Gregory Morse
 */
public class A131632 extends BaseTriangle {

  private final LabeledBlockProfiles mCounts = new LabeledBlockProfiles(LabeledBlockProfiles.Mode.DISTINCT);

  /** Construct the sequence. */
  public A131632() {
    super(1, 1, 1, n -> (Functions.SQRT.i(8L * (n + 1) + 1) - 1) / 2);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return mCounts.count(n, k, n);
  }
}
