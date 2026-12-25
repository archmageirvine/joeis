package irvine.oeis.transform;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;

/**
 * Aerated product using direct convolution at small strides and a logarithmic derivative at large strides.
 * @author Gregory Morse
 */
public class SplitAeratedProductSequence extends Sequence0 {
  private final Sequence mSource;
  private final List<Z> mInput = new ArrayList<>();
  private final List<List<Z>> mPrefix = new ArrayList<>();
  private final List<Z> mInputLog = new ArrayList<>(List.of(Z.ZERO));
  private final List<Z> mTailLog = new ArrayList<>(List.of(Z.ZERO));
  private final List<Z> mTail = new ArrayList<>(List.of(Z.ONE));

  /**
   * Choose the source series and the number of strides computed directly.
   * @param source unit power series
   * @param split number of low-stride factors multiplied directly
   */
  protected SplitAeratedProductSequence(final Sequence source, final int split) {
    mSource = source;
    for (int d = 0; d < split; ++d) {
      mPrefix.add(new ArrayList<>(List.of(Z.ONE)));
    }
  }

  private Z lowStrides(final int n) {
    Z current = mInput.get(n);
    mPrefix.get(0).add(current);
    for (int d = 2; d <= mPrefix.size(); ++d) {
      final List<Z> previous = mPrefix.get(d - 2);
      for (int j = 1; j <= n / d; ++j) {
        current = current.add(previous.get(n - d * j).multiply(mInput.get(j)));
      }
      mPrefix.get(d - 1).add(current);
    }
    return current;
  }

  private Z highStrides(final int n) {
    final int split = mPrefix.size();
    while (mInputLog.size() <= n / (split + 1)) {
      final int k = mInputLog.size();
      Z value = mInput.get(k).multiply(k);
      for (int j = 1; j < k; ++j) {
        value = value.subtract(mInputLog.get(j).multiply(mInput.get(k - j)));
      }
      mInputLog.add(value);
    }
    Z log = Z.ZERO;
    for (int j = 1; j < mInputLog.size(); ++j) {
      if (n % j == 0) {
        log = log.add(mInputLog.get(j).multiply(n / j));
      }
    }
    mTailLog.add(log);
    Z sum = log;
    for (int j = split + 1; j <= n - split - 1; ++j) {
      sum = sum.add(mTailLog.get(j).multiply(mTail.get(n - j)));
    }
    return sum.divide(n);
  }

  @Override
  public Z next() {
    final int n = mInput.size();
    mInput.add(mSource.next());
    if (n == 0) {
      if (!Z.ONE.equals(mInput.get(0))) {
        throw new IllegalArgumentException("Expected a unit series");
      }
      return Z.ONE;
    }
    Z value = lowStrides(n);
    mTail.add(highStrides(n));
    final List<Z> low = mPrefix.get(mPrefix.size() - 1);
    for (int j = mPrefix.size() + 1; j <= n; ++j) {
      value = value.add(low.get(n - j).multiply(mTail.get(j)));
    }
    return value;
  }
}
