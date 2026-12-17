package irvine.oeis.prime;

import java.util.ArrayList;
import java.util.BitSet;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Largest primes in Wieferich cycles.
 * @author Gregory Morse
 */
public class WieferichCycles extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final ArrayList<Z> mPrimes = new ArrayList<>();
  private final ArrayList<ArrayList<Integer>> mEdges = new ArrayList<>();
  private final int mLength;

  /**
   * Construct the sequence.
   * @param length length of the cycle, or zero to follow least successors only
   */
  protected WieferichCycles(final int length) {
    mLength = length;
  }

  private void connect(final int i, final int j) {
    final ArrayList<Integer> edges = mEdges.get(i);
    if (mLength != 0 || edges.isEmpty()) {
      final Z q = mPrimes.get(j);
      if (mPrimes.get(i).modPow(q.subtract(1), q.square()).isOne()) {
        edges.add(j);
      }
    }
  }

  private boolean cycle(final int start, final int i, final int remaining, final BitSet used) {
    if (remaining == 1) {
      return mEdges.get(i).contains(start);
    }
    used.set(i);
    for (final int j : mEdges.get(i)) {
      if (!used.get(j) && cycle(start, j, remaining - 1, used)) {
        return true;
      }
    }
    used.clear(i);
    return false;
  }

  private boolean leastCycle(final int start) {
    final BitSet seen = new BitSet();
    int i = start;
    do {
      if (seen.get(i) || mEdges.get(i).isEmpty()) {
        return false;
      }
      seen.set(i);
      i = mEdges.get(i).get(0);
    } while (i != start);
    return true;
  }

  @Override
  public Z next() {
    while (true) {
      final int n = mPrimes.size();
      final Z p = mPrime.nextPrime(n == 0 ? Z.ONE : mPrimes.get(n - 1));
      mPrimes.add(p);
      mEdges.add(new ArrayList<>());
      // A cycle with maximum p uses no prime beyond the current graph.
      for (int k = 0; k < n; ++k) {
        connect(n, k);
        connect(k, n);
      }
      if (mLength == 0 ? leastCycle(n) : cycle(n, n, mLength, new BitSet())) {
        return p;
      }
    }
  }
}
