package irvine.oeis.a335;

import java.util.ArrayList;
import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A335088 a(n) = n! * [x^n] exp(Sum_{k=1..n, gcd(n,k) = 1} x^k / k).
 * @author Gregory Morse
 */
public class A335088 extends Sequence0 {

  private final boolean mCycles;
  private final boolean mDistinct;
  private final ArrayList<Z[]> mWeights = new ArrayList<>();
  private int mN = -1;

  protected A335088(final boolean cycles, final boolean distinct) {
    mCycles = cycles;
    mDistinct = distinct;
  }

  /** Construct the sequence. */
  public A335088() {
    this(true, false);
  }

  @Override
  public Z next() {
    ++mN;
    final Z[] counts = new Z[mN + 1];
    Arrays.fill(counts, Z.ZERO);
    counts[0] = Z.ONE;
    if (!mDistinct) {
      // Cache the choices of the block containing the smallest label.
      final Z[] row = new Z[mN];
      if (mN > 0) {
        row[0] = Z.ONE;
        for (int k = 1; k < mN; ++k) {
          row[k] = mCycles ? row[k - 1].multiply(mN - k) : Binomial.binomial(mN - 1, k);
        }
      }
      mWeights.add(row);
      for (int j = 1; j <= mN; ++j) {
        for (int k = 1; k <= j; ++k) {
          if (Functions.GCD.i(mN, k) == 1) {
            counts[j] = counts[j].add(counts[j - k].multiply(mWeights.get(j)[k - 1]));
          }
        }
      }
      return counts[mN];
    }
    for (int k = 1; k <= mN; ++k) {
      if (Functions.GCD.i(mN, k) == 1) {
        final Z weight = mCycles ? Functions.FACTORIAL.z(k - 1) : Z.ONE;
        // Descending order uses each block size at most once.
        for (int j = mN; j >= k; --j) {
          counts[j] = counts[j].add(counts[j - k].multiply(Binomial.binomial(j, k)).multiply(weight));
        }
      }
    }
    return counts[mN];
  }
}
