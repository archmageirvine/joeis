package irvine.oeis.tree;

import java.util.HashSet;
import java.util.TreeMap;
import java.util.function.BiFunction;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Distinct nodes in increasing order for a tree generated from one edge.
 * @author Gregory Morse
 */
public class IncreasingTreeNodes extends AbstractSequence {

  private final TreeMap<Z, HashSet<Z>> mParents = new TreeMap<>();
  private final BiFunction<Z, Z, Z[]> mChildren;

  /**
   * Construct the sequence.
   * @param offset first index
   * @param x initial parent
   * @param y initial child
   * @param children successors of an edge, nondecreasing along each path after the first edge
   */
  public IncreasingTreeNodes(final int offset, final long x, final long y, final BiFunction<Z, Z, Z[]> children) {
    super(offset);
    mChildren = children;
    mParents.put(Z.valueOf(x), new HashSet<>());
    add(Z.valueOf(x), Z.valueOf(y));
  }

  private void add(final Z x, final Z y) {
    mParents.computeIfAbsent(y, k -> new HashSet<>()).add(x);
  }

  @Override
  public Z next() {
    final Z y = mParents.firstKey();
    // Equal labels may have different parents and thus different children.
    do {
      for (final Z x : mParents.pollFirstEntry().getValue()) {
        for (final Z z : mChildren.apply(x, y)) {
          if (!x.equals(y) || !y.equals(z)) {
            add(y, z);
          }
        }
      }
    } while (mParents.containsKey(y));
    return y;
  }
}
