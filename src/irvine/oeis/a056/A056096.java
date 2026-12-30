package irvine.oeis.a056;

import java.util.ArrayList;
import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A056096 Maximum value in the distribution by first value of Prufer code of noncrossing spanning trees on a circle of n+2 points; perhaps the number whose Prufer code starts with 2.
 * @author Gregory Morse
 */
public class A056096 extends AbstractSequence {

  // Cut at the first vertex. Its children form a sequence of branches.
  // A branch consists of a left forest, its root, and a right forest.
  private final ArrayList<Z> mForests = new ArrayList<>();
  private final ArrayList<Z> mBranches = new ArrayList<>();
  // Distribution of the neighbor of the first leaf in each forest.
  // Index 0 denotes the external parent, indices 1..s the forest vertices.
  private final ArrayList<Z[]> mNeighbors = new ArrayList<>();
  private final boolean mMax;

  /**
   * Construct the sequence of extrema.
   * @param max select maxima rather than minima
   */
  protected A056096(final boolean max) {
    super(3);
    mMax = max;
    mForests.add(Z.ONE);
    mForests.add(Z.ONE);
    mBranches.add(Z.ZERO);
    mBranches.add(Z.ONE);
    mNeighbors.add(new Z[] {Z.ZERO});
    mNeighbors.add(new Z[] {Z.ONE, Z.ZERO});
  }

  /** Construct the sequence. */
  public A056096() {
    this(true);
  }

  @Override
  public Z next() {
    final int s = mForests.size();
    final Z[] counts = new Z[s + 1];
    Arrays.fill(counts, Z.ZERO);
    counts[0] = mForests.get(s - 1);
    // With at least two branches, remove the last branch.
    for (int i = 1; i < s; ++i) {
      final Z[] prev = mNeighbors.get(i);
      for (int j = 1; j <= i; ++j) {
        counts[j] = counts[j].add(prev[j].multiply(mBranches.get(s - i)));
      }
    }
    // With just one branch the first vertex itself is a leaf.
    // For the next iteration we instead need the first leaf within that branch.
    Z result = counts[0];
    Z branches = Z.ZERO;
    for (int left = 0; left < s; ++left) {
      final Z right = mForests.get(s - 1 - left);
      final Z ways = mForests.get(left).multiply(right);
      branches = branches.add(ways);
      final Z weight = counts[left + 1].add(ways);
      result = mMax ? result.max(weight) : result.min(weight);
    }
    mBranches.add(branches);
    // If the left forest is empty the first leaf is in the right forest.
    final Z[] right = mNeighbors.get(s - 1);
    for (int j = 0; j < s; ++j) {
      counts[j + 1] = counts[j + 1].add(right[j]);
    }
    for (int left = 1; left < s; ++left) {
      final Z[] prev = mNeighbors.get(left);
      for (int j = 0; j <= left; ++j) {
        final int neighbor = j == 0 ? left + 1 : j;
        counts[neighbor] = counts[neighbor].add(prev[j].multiply(mForests.get(s - 1 - left)));
      }
    }
    mNeighbors.add(counts);
    mForests.add(Arrays.stream(counts).reduce(Z.ZERO, Z::add));
    return result;
  }
}
