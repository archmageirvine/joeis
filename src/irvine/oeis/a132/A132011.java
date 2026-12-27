package irvine.oeis.a132;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A132011 Number of partitions of n into distinct parts such that 3*u&lt;=v for all pairs (u,v) of parts with u&lt;v.
 * @author Gregory Morse
 */
public class A132011 extends Sequence0 {

  private final int mBase;
  private final boolean mCountParts;
  private Z[] mTerms = new Z[0];
  private int mN = -1;

  protected A132011(final int base, final boolean countParts) {
    mBase = base;
    mCountParts = countParts;
  }

  /** Construct the sequence. */
  public A132011() {
    this(3, false);
  }

  @Override
  public Z next() {
    if (++mN == mTerms.length) {
      // Successive excesses over base times the preceding part have
      // weights 1, 1 + base, 1 + base + base^2, ... in the total.
      final Z[] counts = new Z[2 * mN + 1];
      Arrays.fill(counts, Z.ZERO);
      counts[0] = Z.ONE;
      mTerms = mCountParts ? new Z[counts.length] : counts;
      if (mCountParts) {
        Arrays.fill(mTerms, Z.ZERO);
      }
      for (long r = 1; r < counts.length; r = mBase * r + 1) {
        final int k = (int) r;
        for (int i = k; i < counts.length; ++i) {
          counts[i] = counts[i].add(counts[i - k]);
          if (mCountParts) {
            mTerms[i] = mTerms[i].add(mTerms[i - k]).add(counts[i - k]);
          }
        }
      }
    }
    return mTerms[mN];
  }
}
