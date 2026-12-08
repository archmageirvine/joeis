package irvine.oeis.a144;

import java.util.PriorityQueue;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A144712 Ordered sequence of Fibonomial coefficients.
 * @author Gregory Morse
 */
public class A144712 extends Sequence1 {

  private static final class Row implements Comparable<Row> {
    private final int mN;
    private int mK = 1;
    private Z mValue;

    Row(final int n, final Z first) {
      mN = n;
      mValue = first;
    }

    private boolean advance() {
      if (mK == mN / 2) {
        return false;
      }
      mValue = mValue.multiply(Functions.FIBONACCI.z(mN - mK)).divide(Functions.FIBONACCI.z(++mK));
      return true;
    }

    @Override
    public int compareTo(final Row other) {
      return mValue.compareTo(other.mValue);
    }
  }

  private final PriorityQueue<Row> mRows = new PriorityQueue<>();
  private int mN = 3;
  private Z mPrevious = null;
  private Z mFirst = Functions.FIBONACCI.z(mN);

  @Override
  public Z next() {
    if (mPrevious == null) {
      mPrevious = Z.ONE; // The outside entries of every row are 1.
      return mPrevious;
    }
    while (true) {
      // Interior half-rows are nondecreasing; their minima are F(n).
      while (mRows.isEmpty() || mFirst.compareTo(mRows.peek().mValue) <= 0) {
        mRows.add(new Row(mN, mFirst));
        mFirst = Functions.FIBONACCI.z(++mN);
      }
      final Row row = mRows.remove();
      final Z value = row.mValue;
      if (row.advance()) {
        mRows.add(row);
      }
      if (!value.equals(mPrevious)) {
        mPrevious = value;
        return value;
      }
    }
  }
}
