package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.MemoryFunctionInt2;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Counts labeled set partitions with parity conditions on elements and blocks.
 * @author Gregory Morse
 */
public final class ParityBlockCounts {
  private final LabeledBlockCounts mChoose = new LabeledBlockCounts();
  private final List<Z> mOdd = new ArrayList<>(List.of(Z.ONE));
  private final List<Z> mEven = new ArrayList<>(List.of(Z.ONE));
  private final List<Z[]> mOddProfiles = new ArrayList<>(List.<Z[]>of(new Z[] {Z.ONE}));

  private Z parity(final int n, final boolean odd) {
    final List<Z> terms = odd ? mOdd : mEven;
    while (terms.size() <= n) {
      final int j = terms.size();
      final Z[] choose = mChoose.binomial(j - 1);
      Z total = Z.ZERO;
      for (int s = odd ? 1 : 2; s <= j; s += 2) {
        total = total.add(choose[s - 1].multiply(terms.get(j - s)));
      }
      terms.add(total);
    }
    return terms.get(n);
  }

  /**
   * Count partitions in which each element has the parity of its block size.
   * @param n number of labels
   * @return the number of partitions
   */
  public Z matchingSizes(final int n) {
    return parity(n - n / 2, true).multiply(parity(n / 2, false));
  }

  /**
   * Count partitions with at most one distinguished element in any block.
   * @param ordinary number of ordinary elements
   * @param marked number of distinguished elements
   * @return the number of partitions
   */
  public Z separate(final int ordinary, final int marked) {
    final Z[] choose = mChoose.binomial(ordinary);
    Z total = Z.ZERO;
    Z power = Z.ONE;
    for (int k = 0; k <= ordinary; ++k) {
      total = total.add(choose[k].multiply(power).multiply(Functions.BELL.z(ordinary - k)));
      power = power.multiply(marked);
    }
    return total;
  }

  /**
   * Count partitions in which the sum of each block is odd.
   * @param n number of labels
   * @return the number of partitions
   */
  public Z oddBlockSums(final int n) {
    final int odd = n - n / 2;
    while (mOddProfiles.size() <= odd) {
      final int j = mOddProfiles.size();
      final Z[] row = new Z[j + 1];
      Arrays.fill(row, Z.ZERO);
      final Z[] choose = mChoose.binomial(j - 1);
      for (int s = 1; s <= j; s += 2) {
        final Z[] previous = mOddProfiles.get(j - s);
        for (int k = 0; k < previous.length; ++k) {
          row[k + 1] = row[k + 1].add(choose[s - 1].multiply(previous[k]));
        }
      }
      mOddProfiles.add(row);
    }
    Z total = Z.ZERO;
    final Z[] profile = mOddProfiles.get(odd);
    for (int k = 0; k < profile.length; ++k) {
      if (!profile[k].isZero()) {
        total = total.add(profile[k].multiply(Z.valueOf(k).pow(n / 2)));
      }
    }
    return total;
  }

  private Z paired(final int n, final int m, final boolean match) {
    Z total = Z.ZERO;
    for (int k = 0; k <= Math.min(n, m); ++k) {
      final Z choices = Functions.STIRLING2.z(n, k).multiply(Functions.STIRLING2.z(m, k));
      total = total.add(match ? choices.multiply(Functions.FACTORIAL.z(k)) : choices);
    }
    return total;
  }

  private final MemoryFunctionInt2<Z> mPure = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int m) {
      return paired(n, m, false);
    }
  };

  private final MemoryFunctionInt2<Z> mMixed = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int m) {
      return paired(n, m, true);
    }
  };

  /**
   * Count partitions with equal numbers of all-odd and all-even blocks.
   * @param n number of labels
   * @return the number of partitions
   */
  public Z balancedPureBlocks(final int n) {
    final int even = n / 2;
    final int odd = n - even;
    final Z[] oddChoose = mChoose.binomial(odd);
    final Z[] evenChoose = mChoose.binomial(even);
    Z total = Z.ZERO;
    for (int j = 0; j <= odd; ++j) {
      for (int k = 0; k <= even; ++k) {
        // Select labels for pure blocks; the rest are paired into mixed blocks.
        total = total.add(oddChoose[j].multiply(evenChoose[k]).multiply(mPure.get(j, k)).multiply(mMixed.get(odd - j, even - k)));
      }
    }
    return total;
  }
}
