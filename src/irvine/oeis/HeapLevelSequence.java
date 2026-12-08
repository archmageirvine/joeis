package irvine.oeis;

import java.util.function.BinaryOperator;

import irvine.math.z.Z;

/**
 * Fold the levels of a binary-heap permutation with an initial singleton at index 0.
 * The successive level sizes are 1, 1, 2, 4, 8, and so on.
 * @author Gregory Morse
 */
public class HeapLevelSequence extends Sequence0 {

  private final Sequence mTree;
  private final Z mIdentity;
  private final BinaryOperator<Z> mOperation;
  private Z mWidth = Z.ONE;
  private boolean mInitial = true;

  /**
   * Construct the level statistic.
   * @param tree labels in index order starting at 0
   * @param identity initial value in each level
   * @param operation accumulator
   */
  public HeapLevelSequence(final Sequence tree, final Z identity, final BinaryOperator<Z> operation) {
    mTree = tree;
    mIdentity = identity;
    mOperation = operation;
  }

  @Override
  public Z next() {
    Z result = mIdentity;
    for (Z k = mWidth; !k.isZero(); k = k.subtract(1)) {
      result = mOperation.apply(result, mTree.next());
    }
    if (mInitial) {
      mInitial = false;
    } else {
      mWidth = mWidth.multiply2();
    }
    return result;
  }
}
