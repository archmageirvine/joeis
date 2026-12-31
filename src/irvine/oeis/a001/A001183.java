package irvine.oeis.a001;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A001183 Number of nontrivial Baxter permutations of length 2n-1.
 * @author Gregory Morse
 */
public class A001183 extends Sequence1 {

  private final boolean mClasses;
  private int mN = 0;
  private int[] mP;
  private boolean[] mUsed;

  protected A001183(final boolean classes) {
    mClasses = classes;
  }

  /** Construct the sequence. */
  public A001183() {
    this(false);
  }

  private int[] reverseComplement(final int[] p) {
    final int last = p.length - 1;
    final int[] q = new int[p.length];
    for (int k = 0; k <= last; ++k) {
      q[k] = last - p[last - k];
    }
    return q;
  }

  private boolean canonical() {
    final int[] inverse = new int[mP.length];
    for (int k = 0; k < mP.length; ++k) {
      inverse[mP[k]] = k;
    }
    return Arrays.compare(mP, inverse) <= 0
      && Arrays.compare(mP, reverseComplement(mP)) <= 0
      && Arrays.compare(mP, reverseComplement(inverse)) <= 0;
  }

  private Z place(final int k, final int x) {
    if (k == x || ((k ^ x) & 1) != 0) {
      return Z.ZERO;
    }
    mP[k] = x;
    if (k + 1 == mP.length) {
      return !mClasses || canonical() ? Z.ONE : Z.ZERO;
    }
    mUsed[x] = true;
    final Z count = extend(k, -1).add(extend(k, 1));
    mUsed[x] = false;
    return count;
  }

  // Boyce's alternating intervals, with positions numbered from zero.
  // Between successive images all intervening values must already be
  // used on a down-interval, and must be unused on an up-interval.
  private Z extend(final int k, final int step) {
    final boolean down = (k & 1) == 0;
    Z sum = Z.ZERO;
    for (int x = mP[k] + step; x >= 0 && x < mP.length; x += step) {
      if (!mUsed[x]) {
        sum = sum.add(place(k + 1, x));
      }
      if (mUsed[x] != down) {
        break;
      }
    }
    return sum;
  }

  @Override
  public Z next() {
    mP = new int[2 * ++mN + 1];
    mUsed = new boolean[mP.length];
    Z sum = Z.ZERO;
    for (int x = 2; x < mP.length; x += 2) {
      sum = sum.add(place(0, x));
    }
    return sum;
  }
}
