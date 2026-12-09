package irvine.oeis.a275;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.MatrixCarlitzCompositionSequence;
import irvine.oeis.triangle.Triangle;

/**
 * A275080 Triangle g(n,m) by rows: the number of m-compositions of Carlitz type of n without zero rows.
 * @author Gregory Morse
 */
public class A275080 extends Triangle {

  /** Construct the sequence. */
  public A275080() {
    super();
  }

  private final List<DirectSequence> mCounts = new ArrayList<>();

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    while (mCounts.size() < k) {
      mCounts.add(DirectSequence.create(new MatrixCarlitzCompositionSequence(mCounts.size() + 1)));
    }
    Z result = Z.ZERO;
    for (int j = 1; j <= k; ++j) {
      final Z term = Binomial.binomial(k, j).multiply(mCounts.get(j - 1).a(n));
      result = ((k - j) & 1) == 0 ? result.add(term) : result.subtract(term);
    }
    return result;
  }
}
