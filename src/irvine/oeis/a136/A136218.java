package irvine.oeis.a136;

import java.util.ArrayList;
import java.util.List;
import java.util.function.LongUnaryOperator;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A136218 Triangle, read by rows of A136219(n) terms, where row n+1 is generated from row n by first inserting zeros in row n at positions {[m*(m+7)/6], m&gt;=0} and then taking partial sums, starting with a '1' in row 0.
 * @author Gregory Morse
 */
public class A136218 extends Sequence0 {

  private final LongUnaryOperator mPosition;
  private final boolean mFirstOnly;
  private List<Z> mRow = List.of(Z.ONE);
  private int mK;

  protected A136218(final boolean firstOnly) {
    this(A136217::position, firstOnly);
  }

  protected A136218(final LongUnaryOperator position, final boolean firstOnly) {
    mPosition = position;
    mFirstOnly = firstOnly;
  }

  /** Construct the sequence. */
  public A136218() {
    this(false);
  }

  @Override
  public Z next() {
    if (mK >= mRow.size()) {
      final List<Z> row = new ArrayList<>();
      int m = 0;
      for (final Z v : mRow) {
        while (row.size() == mPosition.applyAsLong(m)) {
          row.add(Z.ZERO);
          ++m;
        }
        row.add(v);
      }
      for (int i = row.size() - 2; i >= 0; --i) {
        row.set(i, row.get(i).add(row.get(i + 1)));
      }
      mRow = row;
      mK = 0;
    }
    final Z result = mRow.get(mK);
    mK = mFirstOnly ? mRow.size() : mK + 1;
    return result;
  }
}
