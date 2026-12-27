package irvine.oeis.a103;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A103738 a(n) = n! * (sum of reciprocals of parts in all partitions of n into distinct parts).
 * @author Gregory Morse
 */
public class A103738 extends Sequence1 {

  private final boolean mCycles;
  private int mN;
  private Z[] mTerms = new Z[1];

  protected A103738(final boolean cycles) {
    mCycles = cycles;
  }

  /** Construct the sequence. */
  public A103738() {
    this(false);
  }

  @Override
  public Z next() {
    if (++mN == mTerms.length) {
      mTerms = new Z[2 * mN];
      Arrays.fill(mTerms, Z.ZERO);
      final Z[] counts = new Z[mTerms.length];
      Arrays.fill(counts, Z.ZERO);
      counts[0] = Z.ONE;
      Z falling = Z.ONE;
      for (int k = 1; k < counts.length; ++k) {
        // Mark a part of size k with weight 1/k, or mark one k-cycle.
        falling = falling.multiply(counts.length - k);
        Z factor = falling.divide(k);
        for (int i = counts.length - 1; i >= k; --i) {
          final Z weight = mCycles ? factor : factor.multiply(k);
          mTerms[i] = mTerms[i].add(mTerms[i - k].multiply(weight)).add(counts[i - k].multiply(factor));
          counts[i] = counts[i].add(counts[i - k].multiply(weight));
          factor = factor.multiply(i - k).divide(i);
        }
      }
    }
    return mTerms[mN];
  }
}
