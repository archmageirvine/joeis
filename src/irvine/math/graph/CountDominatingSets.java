package irvine.math.graph;

/**
 * Count vertex sets using closed neighbourhoods of a small graph.
 * @author Gregory Morse
 */
public final class CountDominatingSets {

  private final long[] mClosed;
  private final long mAll;

  /**
   * Construct the counter.
   * @param graph undirected graph of order at most 62
   */
  public CountDominatingSets(final Graph graph) {
    if (graph.order() > 62) {
      throw new UnsupportedOperationException();
    }
    mClosed = new long[graph.order()];
    for (int v = 0; v < mClosed.length; ++v) {
      mClosed[v] = GraphUtils.neighbours(graph, v) | (1L << v);
    }
    mAll = (1L << graph.order()) - 1;
  }

  private long dominating(final long available, final long covered, final boolean connected) {
    if (covered == mAll) {
      // Every remaining vertex can now be included independently.
      return 1L << Long.bitCount(available);
    }
    long choices = connected && covered != 0 ? available & covered : available;
    long remaining = available;
    long count = 0;
    while (choices != 0) {
      final long bit = Long.lowestOneBit(choices);
      choices ^= bit;
      remaining ^= bit;
      count += dominating(remaining, covered | mClosed[Long.numberOfTrailingZeros(bit)], connected);
    }
    return count;
  }

  /**
   * Count dominating sets.
   * @param connected require the induced subgraph to be connected
   * @return number of sets
   */
  public long dominating(final boolean connected) {
    return dominating(mAll, 0, connected);
  }

  // Every selected vertex must have a private neighbour (possibly itself).
  private boolean privateNeighbours(long set, final long unique) {
    while (set != 0) {
      if ((mClosed[Long.numberOfTrailingZeros(set)] & unique) == 0) {
        return false;
      }
      set &= set - 1;
    }
    return true;
  }

  private long search(final long set, final long covered, final long unique, final long available, final boolean maximal, final boolean dominate) {
    long count = 0;
    boolean extendible = false;
    long choices = maximal ? mAll ^ set : available;
    while (choices != 0) {
      final long bit = Long.lowestOneBit(choices);
      choices ^= bit;
      final long nb = mClosed[Long.numberOfTrailingZeros(bit)];
      if ((nb & ~covered) != 0 && privateNeighbours(set, unique & ~nb)) {
        extendible = true;
        if ((available & bit) != 0) {
          count += search(set | bit, covered | nb, (unique & ~nb) | (nb & ~covered), available & choices, maximal, dominate);
        }
      }
    }
    return count + ((!maximal || !extendible) && (!dominate || covered == mAll) ? 1 : 0);
  }

  /**
   * Count irredundant sets.
   * @param maximal require maximality under inclusion
   * @return number of sets
   */
  public long irredundant(final boolean maximal) {
    return search(0, 0, 0, mAll, maximal, false);
  }

  /**
   * Count minimal dominating sets, precisely the dominating irredundant sets.
   * @return number of sets
   */
  public long minimalDominating() {
    return search(0, 0, 0, mAll, false, true);
  }
}
