package irvine.oeis.tree;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.function.Function;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Breadth-first traversal of a tree, visiting each value only once.
 * @author Gregory Morse
 */
public class DistinctTreeSequence extends AbstractSequence {

  private final ArrayDeque<Z> mQueue = new ArrayDeque<>();
  private final HashSet<Z> mSeen = new HashSet<>();
  private final Function<Z, Z[]> mChildren;

  /**
   * Construct the sequence.
   * @param offset first index
   * @param root initial value
   * @param children ordered children of a node
   */
  public DistinctTreeSequence(final int offset, final Z root, final Function<Z, Z[]> children) {
    super(offset);
    mChildren = children;
    mQueue.add(root);
    mSeen.add(root);
  }

  @Override
  public Z next() {
    final Z x = mQueue.remove();
    for (final Z y : mChildren.apply(x)) {
      if (mSeen.add(y)) {
        mQueue.add(y);
      }
    }
    return x;
  }
}
