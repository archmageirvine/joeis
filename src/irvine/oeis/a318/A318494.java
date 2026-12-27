package irvine.oeis.a318;

import irvine.math.group.IntegerField;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.transform.EulerTransformUtils;

/**
 * A318494 Number of rooted simple connected graphs on n unlabeled nodes where every block is a complete graph with nonroot nodes of two colors.
 * @author Gregory Morse
 */
public class A318494 extends Sequence1 {
  // After Andrew Howroyd.
  private final EulerTransformUtils.Accumulator<Z> mRoots = new EulerTransformUtils.Accumulator<>(IntegerField.SINGLETON);
  private final EulerTransformUtils.Accumulator<Z> mBlocks = new EulerTransformUtils.Accumulator<>(IntegerField.SINGLETON);
  private Z mCount = Z.ONE;

  @Override
  public Z next() {
    final Z count = mCount;
    mCount = mBlocks.append(mRoots.append(count.multiply2()));
    return count;
  }
}
