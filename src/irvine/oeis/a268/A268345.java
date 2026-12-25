package irvine.oeis.a268;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a000.A000009;

/**
 * A268345 Number of partitions of (2, n) into a sum of distinct pairs.
 * @author Gregory Morse
 */
public class A268345 extends Sequence0 {

  private final A000009 mDistinctPartitions = new A000009();
  private final List<Z> mInput = new ArrayList<>();
  private final List<Z> mOutput = new ArrayList<>();
  private final long[] mNumerator;
  private final long[] mDenominator;

  /** Construct the sequence. */
  public A268345() {
    this(new long[] {1, 1, -1}, new long[] {1, -1, -1, 1});
  }

  /**
   * Construct a fixed first-coordinate column.
   * @param numerator numerator of the rational factor multiplying the distinct partition g.f.
   * @param denominator denominator of the rational factor, with constant term one
   */
  protected A268345(final long[] numerator, final long[] denominator) {
    mNumerator = numerator.clone();
    mDenominator = denominator.clone();
  }

  @Override
  public Z next() {
    final int n = mOutput.size();
    mInput.add(mDistinctPartitions.next());
    Z total = Z.ZERO;
    for (int j = 0; j <= n && j < mNumerator.length; ++j) {
      total = total.add(mInput.get(n - j).multiply(mNumerator[j]));
    }
    for (int j = 1; j <= n && j < mDenominator.length; ++j) {
      total = total.subtract(mOutput.get(n - j).multiply(mDenominator[j]));
    }
    mOutput.add(total);
    return total;
  }
}
