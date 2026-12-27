package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Labelled words in which letter k is absent or occurs at least k times.
 * @author Gregory Morse
 */
public class MinimumLetterMultiplicity extends Sequence0 {

  /** Choice of decorations on the occurrences of a letter. */
  protected enum Mode {
    PLAIN, MARK, SELECT
  }

  private final Mode mMode;
  private final List<Z[]> mBinomial = new ArrayList<>();
  private final List<List<Z>> mFactorLogs = new ArrayList<>();
  private final List<Z> mLog = new ArrayList<>();
  private final List<Z> mTerms = new ArrayList<>();

  /**
   * Choose the decoration on each nonempty set of occurrences.
   * @param mode decoration
   */
  protected MinimumLetterMultiplicity(final Mode mode) {
    mMode = mode;
  }

  private void binomialRow(final int n) {
    final Z[] row = new Z[n + 1];
    row[0] = Z.ONE;
    row[n] = Z.ONE;
    if (n > 1) {
      final Z[] prior = mBinomial.get(n - 1);
      for (int j = 1; j < n; ++j) {
        row[j] = prior[j - 1].add(prior[j]);
      }
    }
    mBinomial.add(row);
  }

  private Z weight(final int occurrences, final int letter) {
    switch (mMode) {
      case SELECT:
        return mBinomial.get(occurrences)[letter];
      case MARK:
        return Z.valueOf(occurrences);
      default:
        return Z.ONE;
    }
  }

  private Z factorLog(final int n, final int k, final Z[] row) {
    Z value = weight(n, k);
    if (n >= 2L * k) {
      final List<Z> history = mFactorLogs.get(k - 1);
      // F_k' = F_k (log F_k)' in the exponential basis.
      for (int j = k; j <= n - k; ++j) {
        final Z previous = j < 2L * k ? weight(j, k) : history.get(j - 2 * k);
        if (!previous.isZero()) {
          value = value.subtract(row[j - 1].multiply(previous).multiply(weight(n - j, k)));
        }
      }
      history.add(value);
    }
    return value;
  }

  @Override
  public Z next() {
    final int n = mTerms.size();
    binomialRow(n);
    if (n == 0) {
      mLog.add(Z.ZERO);
      mTerms.add(Z.ONE);
      return Z.ONE;
    }
    if ((n & 1) == 0) {
      mFactorLogs.add(new ArrayList<>());
    }
    final Z[] row = mBinomial.get(n - 1);
    Z logarithm = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      logarithm = logarithm.add(factorLog(n, k, row));
    }
    mLog.add(logarithm);
    Z sum = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      sum = sum.add(row[k - 1].multiply(mLog.get(k)).multiply(mTerms.get(n - k)));
    }
    mTerms.add(sum);
    return sum;
  }
}
