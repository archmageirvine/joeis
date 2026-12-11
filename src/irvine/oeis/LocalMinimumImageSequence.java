package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * Counts distinct local-minimum images of strips over a finite chain.
 * @author Gregory Morse
 */
public class LocalMinimumImageSequence extends Sequence1 {

  private static final int CACHED_EDGES = 4000000;

  private static final class Profile {
    private final long mKey;
    private final int mIndex;
    private final boolean mAccept;
    private int[] mFollowers;
    private Z mCount;
    private Z mNext;

    private Profile(final long key, final int index, final boolean accept) {
      mKey = key;
      mIndex = index;
      mAccept = accept;
    }
  }

  private final int mWidth;
  private final int mAlphabet;
  private final Directions mDirections;
  private final int mWords;
  private final int mWordBits;
  private final int mRowMask;
  private final int mLevelBits;
  private final int mLevelMask;
  private final int mLeft;
  private final int mRight;
  private final int mAbove;
  private final int mAcross;
  private final int mBelow;
  private final int[] mNorth;
  private final int[] mHere;
  private final int[] mSouth;
  private final int[] mNeeded;
  private final int[] mSpread;
  private final int[] mReflectedWord;
  private final int[] mReflectedMask;
  private final int[] mScratch;
  private final List<Profile> mProfiles = new ArrayList<>();
  private final Map<Long, Profile> mLookup = new HashMap<>();
  private int mCachedEdges;
  private boolean mFirst = true;
  private int mN;
  private int mComputed;

  /**
   * Construct the counts for a fixed strip width.
   * @param width strip width
   * @param alphabet number of ordered colors
   * @param directions neighbor directions
   */
  protected LocalMinimumImageSequence(final int width, final int alphabet, final Directions directions) {
    if (width < 1 || alphabet < 2) {
      throw new IllegalArgumentException();
    }
    mWidth = width;
    mAlphabet = alphabet;
    mDirections = directions;
    mLevelBits = Math.multiplyExact(width, alphabet - 1);
    if (2L * mLevelBits + width >= Long.SIZE - 1) {
      throw new UnsupportedOperationException();
    }
    int words = 1;
    for (int j = 0; j < width; ++j) {
      words = Math.multiplyExact(words, alphabet);
    }
    mWords = words;
    mWordBits = Integer.SIZE - Integer.numberOfLeadingZeros(words - 1);
    if (2 * mLevelBits + mWordBits + width >= Long.SIZE) {
      throw new UnsupportedOperationException();
    }
    mRowMask = (1 << width) - 1;
    mLevelMask = (1 << mLevelBits) - 1;
    int left = 0;
    for (int j = 0; j < mLevelBits; j += width) {
      left |= 1 << j;
    }
    mLeft = left;
    mRight = left << (width - 1);
    mAbove = moves(directions, -1);
    mAcross = moves(directions, 0) | 2;
    mBelow = moves(directions, 1);
    final boolean symmetric = reflects(mAbove) && reflects(mAcross) && reflects(mBelow);
    mReflectedWord = symmetric ? new int[words] : null;
    mReflectedMask = symmetric ? new int[mRowMask + 1] : null;
    mNorth = new int[words];
    mHere = new int[words];
    mSouth = new int[words];
    mNeeded = new int[words];
    mScratch = new int[words];
    mSpread = new int[mRowMask + 1];
    for (int row = 0; row <= mRowMask; ++row) {
      mSpread[row] = row * left;
      if (symmetric) {
        mReflectedMask[row] = Integer.reverse(row) >>> (Integer.SIZE - width);
      }
    }
    for (int row = 0; row < words; ++row) {
      int value = row;
      int required = 0;
      int threshold = 0;
      int reflection = 0;
      for (int j = 0; j < width; ++j) {
        final int digit = value % alphabet;
        value /= alphabet;
        reflection = reflection * alphabet + digit;
        if (digit < alphabet - 1) {
          required |= 1 << (j + digit * width);
          threshold |= mLeft << (j + digit * width);
        }
      }
      threshold &= mLevelMask;
      mNeeded[row] = required;
      mNorth[row] = erode(threshold, mAbove);
      mHere[row] = erode(threshold, mAcross);
      mSouth[row] = erode(threshold, mBelow);
      if (symmetric) {
        mReflectedWord[row] = reflection;
      }
    }
  }

  private static int moves(final Directions dirs, final int dy) {
    int mask = 0;
    for (int dx = -1; dx <= 1; ++dx) {
      if (dirs.includes(dy, dx)) {
        mask |= 1 << (dx + 1);
      }
    }
    return mask;
  }

  private static boolean reflects(final int moves) {
    return (moves & 1) == (moves >>> 2 & 1);
  }

  private int dilate(final int bits, final int moves) {
    return ((moves & 1) != 0 ? bits << 1 & ~mLeft & mLevelMask : 0)
      | ((moves & 2) != 0 ? bits : 0)
      | ((moves & 4) != 0 ? bits >>> 1 & ~mRight : 0);
  }

  private int erode(final int bits, final int moves) {
    // Outside the board there is no constraint and no covering center.
    return mLevelMask ^ dilate(bits ^ mLevelMask, moves);
  }

  private int collapse(int required) {
    int sites = 0;
    while (required != 0) {
      sites |= required & mRowMask;
      required >>>= mWidth;
    }
    return sites;
  }

  private long key(final int limit, final int prev, final int row, final int need) {
    return ((((long) limit << mLevelBits | prev) << mWordBits | row) << mWidth) | need;
  }

  private int reflectLevels(final int bits) {
    int reversed = 0;
    for (int k = 0; k < mLevelBits; k += mWidth) {
      reversed |= mReflectedMask[bits >>> k & mRowMask] << k;
    }
    return reversed;
  }

  private int find(final int limit, final int prev, final int row, final int need, final int required) {
    final long forward = key(limit, prev, row, need);
    final long key = mReflectedMask == null ? forward
      : Math.min(forward, key(reflectLevels(limit), reflectLevels(prev), mReflectedWord[row], mReflectedMask[need]));
    final Profile old = mLookup.get(key);
    if (old != null) {
      return old.mIndex;
    }
    // At the bottom only the possible centers of the last row remain.
    final boolean accept = (prev & ~dilate(limit, mBelow)) == 0 && (required & ~dilate(limit, mAcross)) == 0;
    final int index = mProfiles.size();
    final Profile profile = new Profile(key, index, accept);
    mProfiles.add(profile);
    mLookup.put(key, profile);
    return index;
  }

  private int follower(final int step, final int centers, final int required, final int north) {
    final int remaining = required & ~dilate(centers, mAcross);
    final int newLimit = north & mHere[step];
    if ((remaining & ~dilate(newLimit, mBelow)) != 0) {
      return -1;
    }
    final int sites = mNeeded[step] & ~dilate(centers, mAbove);
    return find(newLimit, remaining, step, collapse(sites), sites);
  }

  private int followers(final long key) {
    final long tail = key >>> mWidth;
    final int row = (int) tail & ((1 << mWordBits) - 1);
    final long head = tail >>> mWordBits;
    final int prev = (int) head & mLevelMask;
    final int limit = (int) (head >>> mLevelBits);
    final int required = mNeeded[row] & mSpread[(int) key & mRowMask];
    int size = 0;
    for (int step = 0; step < mWords; ++step) {
      final int centers = limit & mSouth[step];
      if ((prev & ~dilate(centers, mBelow)) == 0) {
        final int to = follower(step, centers, required, mNorth[row]);
        if (to >= 0) {
          mScratch[size++] = to;
        }
      }
    }
    return size;
  }

  private void accumulate(final Z count, final int[] followers, final int length) {
    for (int j = 0; j < length; ++j) {
      final Profile to = mProfiles.get(followers[j]);
      to.mNext = to.mNext == null ? count : to.mNext.add(count);
    }
  }

  private Z advance() {
    Z total = Z.ZERO;
    if (mFirst) {
      mFirst = false;
      for (int row = 0; row < mWords; ++row) {
        final int required = mNeeded[row];
        final Profile profile = mProfiles.get(find(mHere[row], 0, row, collapse(required), required));
        profile.mCount = profile.mCount == null ? Z.ONE : profile.mCount.add(1);
        if (profile.mAccept) {
          total = total.add(1);
        }
      }
    } else {
      final int size = mProfiles.size();
      for (int k = 0; k < size; ++k) {
        final Profile profile = mProfiles.get(k);
        if (profile.mCount != null) {
          if (profile.mFollowers == null) {
            final int length = followers(profile.mKey);
            accumulate(profile.mCount, mScratch, length);
            // Caching is optional; the same full transition is enumerated when uncached.
            if (length <= CACHED_EDGES - mCachedEdges) {
              profile.mFollowers = Arrays.copyOf(mScratch, length);
              mCachedEdges += length;
            }
          } else {
            accumulate(profile.mCount, profile.mFollowers, profile.mFollowers.length);
          }
        }
      }
      for (final Profile profile : mProfiles) {
        profile.mCount = profile.mNext;
        profile.mNext = null;
        if (profile.mAccept && profile.mCount != null) {
          total = total.add(profile.mCount);
        }
      }
    }
    return total;
  }

  @Override
  public Z next() {
    if (++mN < mWidth) {
      // The short dimension is the size of the transfer frontier.
      final LocalMinimumImageSequence other = new LocalMinimumImageSequence(mN, mAlphabet, mDirections.transpose());
      Z total = Z.ZERO;
      for (int k = 0; k < mWidth; ++k) {
        total = other.advance();
      }
      return total;
    }
    Z total = Z.ZERO;
    while (mComputed < mN) {
      total = advance();
      ++mComputed;
    }
    return total;
  }
}
