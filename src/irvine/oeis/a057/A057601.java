package irvine.oeis.a057;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;

/**
 * A057601 a(0) = a(1) = 1; a(n+1) is the number of partitions of n into parts a(k), 0 &lt;= k &lt;= n, each k occurring at most once.
 * @author Sean A. Irvine
 */
public class A057601 extends Sequence0 implements DirectSequence {

  // After Alois P. Heinz
  private int mN = -1;
  private Z[] mTerms = new Z[0];

  private static Z[] expand(final int length) {
    final Z[] terms = new Z[length];
    final Z[] product = new Z[length];
    Arrays.fill(product, Z.ZERO);
    product[0] = Z.ONE;
    terms[0] = Z.ONE;
    for (int k = 0; k < length - 1; ++k) {
      // Include each factor 1 + x^a(k) exactly once, even for equal parts.
      if (terms[k].compareTo(length) < 0) {
        final int step = terms[k].intValue();
        for (int i = length - 1; i >= step; --i) {
          product[i] = product[i].add(product[i - step]);
        }
      }
      terms[k + 1] = product[k];
    }
    return terms;
  }

  @Override
  public Z a(final long n) {
    final int k = Math.toIntExact(n);
    if (k >= mTerms.length) {
      mTerms = expand(Math.max(k + 1, 2 * mTerms.length));
    }
    return mTerms[k];
  }

  @Override
  public Z a(final Z n) {
    return a(n.longValueExact());
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
