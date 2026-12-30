package irvine.oeis.a292;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A292429 Number of matchings in the n-Apollonian network.
 * @author Gregory Morse
 */
public class A292429 extends Sequence1 {

  // The low three bits mark matched corners; bit 3 marks the center.
  private static final class Counts {
    private final Z[] mWays = new Z[16];
    private final int[] mSize = new int[16];

    private Counts() {
      Arrays.fill(mWays, Z.ZERO);
    }

    private void add(final int mask, final int size, final Z ways) {
      if (size > mSize[mask]) {
        mSize[mask] = size;
        mWays[mask] = ways;
      } else if (size == mSize[mask]) {
        mWays[mask] = mWays[mask].add(ways);
      }
    }
  }

  private final boolean mMaximum;
  private Counts mFace = new Counts();

  protected A292429(final boolean maximum) {
    mMaximum = maximum;
    mFace.add(0, 0, Z.ONE);
  }

  /** Construct the sequence. */
  public A292429() {
    this(false);
  }

  private void edge(final Counts counts, final int edge) {
    for (int k = 0; k < 16; ++k) {
      if ((k & edge) == 0 && !counts.mWays[k].isZero()) {
        counts.add(k | edge, counts.mSize[k] + (mMaximum ? 1 : 0), counts.mWays[k]);
      }
    }
  }

  @Override
  public Z next() {
    Counts current = new Counts();
    current.add(0, 0, Z.ONE);
    for (int corner = 1; corner <= 4; corner *= 2) {
      // Glue the subface opposite this corner, replacing it by the center.
      final Counts next = new Counts();
      for (int k = 0; k < 8; ++k) {
        final int mask = (k & corner) == 0 ? k : (k ^ corner) | 8;
        for (int j = 0; j < 16; ++j) {
          if ((mask & j) == 0 && !current.mWays[j].isZero() && !mFace.mWays[k].isZero()) {
            next.add(mask | j, current.mSize[j] + mFace.mSize[k], current.mWays[j].multiply(mFace.mWays[k]));
          }
        }
      }
      current = next;
    }
    for (int corner = 1; corner <= 4; corner *= 2) {
      edge(current, 8 | corner);
    }
    mFace = new Counts();
    for (int j = 0; j < 16; ++j) {
      mFace.add(j & 7, current.mSize[j], current.mWays[j]);
    }
    // Outer edges belong only to the complete network.
    edge(current, 3);
    edge(current, 5);
    edge(current, 6);
    final Counts total = new Counts();
    for (int j = 0; j < 16; ++j) {
      total.add(0, current.mSize[j], current.mWays[j]);
    }
    return total.mWays[0];
  }
}
