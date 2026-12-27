package irvine.oeis.a052;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;

/**
 * A052337 Number of partitions into at most a(1) copies of 1, a(2) copies of 2, ...
 * @author Sean A. Irvine
 */
public class A052337 extends Sequence0 implements DirectSequence {

  // After Alois P. Heinz
  private final int mShift;
  private int mN;
  private Z[] mTerms = new Z[0];

  A052337(final int shift) {
    setOffset(shift);
    mShift = shift;
    mN = shift - 1;
  }

  /** Construct the sequence. */
  public A052337() {
    this(0);
  }

  private Z[] expand(final int length) {
    final Z[] terms = new Z[length];
    // Start with unrestricted partitions. Once a(k) is known, exclude
    // parts k above the cap by multiplying by 1 - x^(k*(a(k)+1)).
    for (int k = 0; k < length; ++k) {
      terms[k] = Functions.PARTITIONS.z(k);
    }
    for (int k = 1; k < length; ++k) {
      if (terms[k - mShift].compareTo((length - 1) / k) < 0) {
        final int step = k * (terms[k - mShift].intValue() + 1);
        for (int i = length - 1; i >= step; --i) {
          terms[i] = terms[i].subtract(terms[i - step]);
        }
      }
    }
    return terms;
  }

  @Override
  public Z a(final long n) {
    final int k = Math.toIntExact(n - mShift);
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
