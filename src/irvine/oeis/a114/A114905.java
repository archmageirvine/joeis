package irvine.oeis.a114;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A114905 Triangle where a(1,1) = 0; a(n,m) = number of terms in row (n-1) which, when added to m, are primes.
 * @author Gregory Morse
 */
public class A114905 extends AbstractSequence {

  private int[] mRow;
  private int mK;

  protected A114905(final int offset, final int start) {
    super(offset);
    mRow = new int[] {start};
  }

  /** Construct the sequence. */
  public A114905() {
    this(1, 0);
  }

  @Override
  public Z next() {
    if (mK == mRow.length) {
      final int[] row = new int[mRow.length + 1];
      for (int k = 0; k < row.length; ++k) {
        for (final int v : mRow) {
          if (Predicates.PRIME.is((long) v + k + getOffset())) {
            ++row[k];
          }
        }
      }
      mRow = row;
      mK = 0;
    }
    return Z.valueOf(mRow[mK++]);
  }
}
