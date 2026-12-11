package irvine.oeis;

import java.util.function.Function;

import irvine.math.z.Z;

/**
 * Counts unlabeled rooted trees whose non-leaf child degrees never decrease.
 * @author Gregory Morse
 */
public final class ThickeningLimbTrees {

  private final MonotoneLimbTrees mCounter = new MonotoneLimbTrees(true, false);

  /**
   * Return the number of trees of a given root degree.
   * @param n number of vertices
   * @param k root outdegree
   * @return the number of trees
   */
  public Z count(final int n, final int k) {
    return mCounter.count(n, k);
  }

  /**
   * Return the number of trees of all root degrees.
   * @param n number of vertices
   * @return the number of trees
   */
  public Z total(final long n) {
    return mCounter.total(n);
  }

  /**
   * Make an indexed view for a fixed outdegree.
   * @param k root outdegree
   * @return the indexed counting function
   */
  public Function<Long, Z> column(final int k) {
    return mCounter.column(k);
  }
}
