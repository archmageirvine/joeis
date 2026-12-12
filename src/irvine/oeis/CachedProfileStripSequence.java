package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

import irvine.math.z.Z;

/**
 * Counts strip completions using indexed, lazily generated profile transitions.
 * The zero profile denotes an empty frontier.
 * @author Gregory Morse
 */
public abstract class CachedProfileStripSequence extends Sequence0 {

  private final Map<Z, Integer> mIds = new HashMap<>();
  private final List<Z> mProfiles = new ArrayList<>();
  private final List<int[]> mTransitions = new ArrayList<>();
  private Z[] mCounts = {Z.ONE};
  private boolean mEmpty = true;

  /** Construct the transfer at the empty frontier. */
  protected CachedProfileStripSequence() {
    intern(Z.ZERO);
  }

  private int intern(final Z profile) {
    final Integer old = mIds.get(profile);
    if (old != null) {
      return old;
    }
    final int id = mProfiles.size();
    mIds.put(profile, id);
    mProfiles.add(profile);
    mTransitions.add(null);
    return id;
  }

  /**
   * Enumerate the legal completions of the current column. Equal
   * successors from distinct completions must be emitted separately.
   * @param profile current frontier
   * @param emit callback for each successor
   */
  protected abstract void transitions(final Z profile, final Consumer<Z> emit);

  @Override
  public Z next() {
    if (mEmpty) {
      mEmpty = false;
      return Z.ONE;
    }
    final int count = mProfiles.size();
    Z[] next = new Z[mCounts.length];
    for (int k = 0; k < count; ++k) {
      final Z weight = mCounts[k];
      if (weight != null) {
        int[] targets = mTransitions.get(k);
        if (targets == null) {
          final List<Integer> ids = new ArrayList<>();
          transitions(mProfiles.get(k), profile -> ids.add(intern(profile)));
          targets = ids.stream().mapToInt(Integer::intValue).toArray();
          mTransitions.set(k, targets);
          if (mProfiles.size() > next.length) {
            next = Arrays.copyOf(next, Math.max(mProfiles.size(), 2 * next.length));
          }
        }
        for (final int target : targets) {
          next[target] = next[target] == null ? weight : next[target].add(weight);
        }
      }
    }
    mCounts = next;
    return next[0] == null ? Z.ZERO : next[0];
  }
}
