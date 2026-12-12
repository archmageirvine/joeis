package irvine.oeis;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Equal-multiplicity words with a minimum spacing between repeated letters.
 * The alphabet is quotiented by relabeling in order of first appearance.
 * @author Gregory Morse
 */
public class SeparatedMultisetWords extends AbstractSequence {

  private final int mFixed;
  private final int mDistance;
  private final boolean mFixedAlphabet;
  private Z[] mBalanced = new Z[0];
  private int mN;

  /**
   * Construct the sequence.
   * @param offset first sequence index
   * @param fixed the fixed dimension
   * @param distance forbidden separation
   * @param fixedAlphabet true when multiplicity is the sequence index
   */
  protected SeparatedMultisetWords(final int offset, final int fixed, final int distance, final boolean fixedAlphabet) {
    super(offset);
    mN = offset - 1;
    mFixed = fixed;
    mDistance = distance;
    mFixedAlphabet = fixedAlphabet;
  }

  private static final class Suffix {
    private final Map<String, Z> mMemo = new HashMap<>();

    private Z count(final int[] free, final int[] recent, final int left) {
      if (left == 0) {
        return Z.ONE;
      }
      final String key = Arrays.toString(free) + Arrays.toString(recent);
      final Z present = mMemo.get(key);
      if (present != null) {
        return present;
      }
      final int release = recent[0];
      final int[] next = recent.clone();
      System.arraycopy(recent, 1, next, 0, recent.length - 1);
      Z total = Z.ZERO;
      for (int j = 1; j < free.length; ++j) {
        final int choices = free[j];
        if (choices != 0) {
          --free[j];
          ++free[release];
          next[next.length - 1] = j - 1;
          total = total.add(count(free, next, left - 1).multiply(choices));
          --free[release];
          ++free[j];
        }
      }
      if (mMemo.size() < 500000) {
        mMemo.put(key, total);
      }
      return total;
    }
  }

  static Z count(final int copies, final int letters, final int distance) {
    if (copies <= 1 || letters == 0) {
      return Z.ONE;
    }
    if (letters <= distance) {
      return Z.ZERO;
    }
    if (letters == distance + 1) {
      return Z.ONE;
    }
    if (distance == 1) {
      return UniformMultisetWordSequence.count(copies, letters, false);
    }
    // The first d labels can be fixed. Only the other labels contribute
    // the relabeling factor when counting suffixes.
    final int freeCount = letters - distance;
    final int[] free = new int[copies + 1];
    free[copies] = freeCount;
    final int[] recent = new int[distance];
    Arrays.fill(recent, copies - 1);
    return new Suffix().count(free, recent, Math.multiplyExact(copies, letters) - distance)
      .divide(Functions.FACTORIAL.z(freeCount));
  }

  private static final class Layer {
    private long[] mKey;
    private Z[] mCount;
    private int mSize;

    private Layer(final int min) {
      final int width = Math.max(16, 2 * Integer.highestOneBit(min));
      mKey = new long[width];
      mCount = new Z[width];
    }

    private int slot(final long key) {
      long h = key ^ (key >>> 33);
      h *= 0xff51afd7ed558ccdL;
      final int mask = mKey.length - 1;
      int at = (int) (h ^ (h >>> 33)) & mask;
      while (mKey[at] != 0 && mKey[at] != key) {
        at = (at + 1) & mask;
      }
      return at;
    }

    private void add(final long raw, final Z count) {
      final long key = raw + 1;
      int s = slot(key);
      if (mKey[s] == key) {
        mCount[s] = mCount[s].add(count);
        return;
      }
      if (3L * mSize >= 2L * mKey.length) {
        final long[] keys = mKey;
        final Z[] counts = mCount;
        mKey = new long[2 * keys.length];
        mCount = new Z[mKey.length];
        for (int i = 0; i < keys.length; ++i) {
          if (keys[i] != 0) {
            final int t = slot(keys[i]);
            mKey[t] = keys[i];
            mCount[t] = counts[i];
          }
        }
        s = slot(key);
      }
      mKey[s] = key;
      mCount[s] = count;
      ++mSize;
    }

    private Z get(final long raw) {
      final Z result = mCount[slot(raw + 1)];
      return result == null ? Z.ZERO : result;
    }
  }

  private boolean extendable(final int count, final int delay, final int remaining, final int horizon) {
    // Even at the largest requested multiplicity, the remaining occurrences
    // need enough intervening slots. Smaller final multiplicities cannot make
    // this inequality easier, since letters > distance + 1.
    return (long) (horizon - count - 1) * (mDistance + 1) + delay + 1 <= remaining;
  }

  private Z[] prefix(final int horizon, final int bits) {
    final int free = mFixed - mDistance;
    final int mask = (1 << bits) - 1;
    final int queueBits = free * bits;
    final long queueMask = (1L << queueBits) - 1;
    final int end = Math.multiplyExact(mFixed, horizon);
    final int[] decoded = new int[free];
    final Z[] result = new Z[horizon + 1];
    result[0] = Z.ONE;
    long seed = 0;
    for (int i = free; i < mFixed; ++i) {
      seed |= 1L << (i * bits);
    }
    Layer layer = new Layer(0);
    layer.add(seed, Z.ONE);
    final Z factorial = Functions.FACTORIAL.z(free);
    for (int t = mDistance + 1; t <= end; ++t) {
      final Layer next = new Layer(layer.mSize);
      final int remaining = end - t;
      for (int q = 0; q < layer.mKey.length; ++q) {
        if (layer.mKey[q] == 0) {
          continue;
        }
        final long state = layer.mKey[q] - 1;
        final long oldQueue = state >>> queueBits;
        final long stay = (oldQueue >>> bits) << queueBits;
        final int release = (int) oldQueue & mask;
        boolean eligible = extendable(release, 0, remaining, horizon);
        for (int j = 1; j < mDistance && eligible; ++j) {
          eligible = extendable((int) (oldQueue >>> (j * bits)) & mask, j, remaining, horizon);
        }
        if (!eligible) {
          continue;
        }
        for (int j = 0; j < free; ++j) {
          decoded[j] = (int) (state >>> (j * bits)) & mask;
        }
        for (int i = 0; i < free; ) {
          final int used = decoded[i];
          int stop = i + 1;
          while (stop < free && decoded[stop] == used) {
            ++stop;
          }
          if (used < horizon && extendable(used + 1, mDistance, remaining, horizon)) {
            final int smallest = i == 0 && stop == 1 ? (free == 1 ? release : decoded[1]) : decoded[0];
            if (extendable(smallest, 0, remaining, horizon)) {
              long packed = 0;
              int index = 0;
              boolean insert = true;
              for (int j = 0; j < free; ++j) {
                if (j != i) {
                  if (insert && release <= decoded[j]) {
                    packed |= (long) release << (index++ * bits);
                    insert = false;
                  }
                  packed |= (long) decoded[j] << (index++ * bits);
                }
              }
              if (insert) {
                packed |= (long) release << (index * bits);
              }
              assert (packed & ~queueMask) == 0;
              final long newState = packed | stay | (long) (used + 1) << ((mFixed - 1) * bits);
              next.add(newState, layer.mCount[q].multiply(stop - i));
            }
          }
          i = stop;
        }
      }
      layer = next;
      if (t % mFixed == 0) {
        final int copies = t / mFixed;
        long balance = 0;
        for (int i = 0; i < mFixed; ++i) {
          balance |= (long) copies << (i * bits);
        }
        result[copies] = layer.get(balance).divide(factorial);
      }
    }
    return result;
  }

  @Override
  public Z next() {
    ++mN;
    if (!mFixedAlphabet) {
      return count(mFixed, mN, mDistance);
    }
    if (mFixed <= mDistance + 1 || mDistance == 1 || mN <= 1) {
      return count(mN, mFixed, mDistance);
    }
    if (mN >= mBalanced.length) {
      final int horizon = Math.addExact(mN, Math.max(1, mN / 4));
      final int bits = Integer.SIZE - Integer.numberOfLeadingZeros(horizon);
      if ((long) bits * mFixed >= Long.SIZE - 1) {
        return count(mN, mFixed, mDistance);
      }
      mBalanced = prefix(horizon, bits);
    }
    return mBalanced[mN];
  }
}
