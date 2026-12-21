package irvine.oeis.tree;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntFunction;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Enriched p-trees counted by weight, with restrictions on leaves and outdegrees.
 * @author Gregory Morse
 */
public class EnrichedPTrees extends AbstractSequence {

  /** Coefficients of a product of weighted partition factors and its logarithmic derivative. */
  public static final class Forests {
    private final List<Z> mWeights = new ArrayList<>();
    private final List<Z> mLog = new ArrayList<>();
    private final List<Z> mCoeffs = new ArrayList<>();

    /** Start with the empty forest. */
    public Forests() {
      mWeights.add(Z.ZERO);
      mLog.add(Z.ZERO);
      mCoeffs.add(Z.ONE);
    }

    // Compute the contribution from forests with at least two trees.
    private Z nonsingletons(final boolean strict) {
      final int n = mCoeffs.size();
      Z log = Z.ZERO;
      for (int k = 1; k <= n / 2; ++k) {
        if (n % k == 0) {
          final int r = n / k;
          log = log.add(mWeights.get(k).pow(r).multiply(strict && (r & 1) == 0 ? -k : k));
        }
      }
      mLog.add(log);
      Z sum = log;
      for (int k = 1; k < n; ++k) {
        sum = sum.add(mLog.get(k).multiply(mCoeffs.get(n - k)));
      }
      final Z coeff = sum.divide(n);
      mCoeffs.add(coeff);
      return coeff;
    }

    /**
     * Append a tree count and compute the number of forests excluding singletons.
     * @param weight number of trees at the next weight
     * @return number of nonsingleton forests at that weight
     */
    public Z next(final Z weight) {
      final Z count = nonsingletons(false);
      include(weight);
      return count;
    }

    private void include(final Z weight) {
      final int n = mWeights.size();
      mWeights.add(weight);
      mLog.set(n, mLog.get(n).add(weight.multiply(n)));
      mCoeffs.set(n, mCoeffs.get(n).add(weight));
    }
  }

  private final Forests mAll = new Forests();
  private final Forests mSigned;
  private final IntFunction<Z> mLeaves;
  private final boolean mStrict;
  private int mN;

  /**
   * Construct the sequence.
   * @param offset first index
   * @param leaves contribution of a single leaf by weight
   * @param strict forbid equal weights among siblings
   * @param oddDegree restrict internal nodes to odd outdegrees
   */
  public EnrichedPTrees(final int offset, final IntFunction<Z> leaves, final boolean strict, final boolean oddDegree) {
    super(offset);
    mSigned = oddDegree ? new Forests() : null;
    mLeaves = leaves;
    mStrict = strict;
    mN = offset - 1;
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    Z t = mAll.nonsingletons(mStrict);
    if (mSigned != null) {
      t = t.subtract(mSigned.nonsingletons(mStrict)).divide2();
    }
    t = t.add(mLeaves.apply(mN));
    mAll.include(t);
    if (mSigned != null) {
      mSigned.include(t.negate());
    }
    return t;
  }
}
