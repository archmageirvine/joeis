package irvine.oeis.a116;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.transform.EulerTransform;

/**
 * A116539 Number of zero-one matrices with n ones and no zero rows or columns and with distinct rows, up to permutation of rows.
 * @author Gregory Morse
 */
public class A116539 extends Sequence0 {

  private final List<Sequence> mSeries = new ArrayList<>();
  private final boolean mDistinct;

  protected A116539(final boolean distinct) {
    mDistinct = distinct;
  }

  /** Construct the sequence. */
  public A116539() {
    this(true);
  }

  /**
   * Generate row multisets by number of ones, excluding zero rows.
   * @param columns number of columns
   * @param distinct whether rows must be distinct
   * @return generating function coefficients starting at degree zero
   */
  public static Sequence rows(final int columns, final boolean distinct) {
    // Replace (1-x^i)^(-1) by (1+x^i) for each row of weight i if distinct.
    return new EulerTransform(0, new LambdaSequence(1, i -> {
      final Z c = Binomial.binomial(columns, i);
      return distinct && (i & 1) == 0 ? c.subtract(Binomial.binomial(columns, i / 2)) : c;
    }), 1L);
  }

  @Override
  public Z next() {
    final int n = mSeries.size();
    mSeries.add(rows(n, mDistinct).skip(n));
    final Z[] counts = new Z[n + 1];
    for (int k = 0; k <= n; ++k) {
      counts[k] = mSeries.get(k).next();
    }
    // Successive differences exclude empty columns by inclusion-exclusion.
    Z sum = counts[0];
    for (int k = 1; k <= n; ++k) {
      for (int i = 0; i <= n - k; ++i) {
        counts[i] = counts[i + 1].subtract(counts[i]);
      }
      sum = sum.add(counts[0]);
    }
    return sum;
  }
}
