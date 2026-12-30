package irvine.oeis.a265;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a008.A008284;

/**
 * A265952 E.g.f.: Product_{k&gt;=1} (1 + exp(x)*x^k).
 * @author Gregory Morse
 */
public class A265952 extends Sequence0 {

  private final A008284 mPartitions = new A008284();
  private final List<Z[]> mRows = new ArrayList<>();
  private final boolean mDistinct;

  /** Construct the sequence. */
  public A265952() {
    this(true);
  }

  /**
   * Construct the sequence.
   * @param distinct whether the parts must be distinct
   */
  protected A265952(final boolean distinct) {
    mDistinct = distinct;
  }

  @Override
  public Z next() {
    final int n = mRows.size();
    final Z[] row = new Z[n + 1];
    mRows.add(row);
    if (n == 0) {
      return Z.ONE;
    }
    // A partition of j into k parts contributes x^j exp(k*x).
    for (int k = 1; k <= n; ++k) {
      final long j = mDistinct ? n - k * (k - 1L) / 2 : n;
      if (j < k) {
        break;
      }
      row[k] = mPartitions.a(j, k);
    }
    Z sum = Z.ZERO;
    for (int j = n; j >= 1; --j) {
      final Z[] terms = mRows.get(j);
      Z moment = Z.ZERO;
      for (int k = 1; k <= j && terms[k] != null; ++k) {
        moment = moment.add(terms[k]);
        terms[k] = terms[k].multiply(k);
      }
      sum = sum.add(moment).multiply(n - j + 1);
    }
    return sum;
  }
}
