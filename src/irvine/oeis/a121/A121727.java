package irvine.oeis.a121;

import java.util.Comparator;
import java.util.PriorityQueue;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A121727 Hypotenuse of primitive Pythagorean triangles sorted on area (A024406), then on hypotenuse.
 * @author Gregory Morse
 */
public class A121727 extends Sequence1 {

  private static final class Row {
    private final long mM;
    private final Z mSquare;
    private long mLo;
    private long mHi;
    private Z mArea;
    private Z mHypotenuse;
    private Z mOdd;
    private Z mEven;

    private Row(final long m) {
      mM = m;
      mSquare = Z.valueOf(m).square();
      mLo = 1 + (m & 1);
      mHi = m - 1;
    }

    private Z area(final long n) {
      return mSquare.subtract(Z.valueOf(n).square()).multiply(n).multiply(mM);
    }

    private boolean advance() {
      while (mLo <= mHi && Functions.GCD.l(mM, mLo) != 1) {
        mLo += 2;
      }
      while (mLo <= mHi && Functions.GCD.l(mM, mHi) != 1) {
        mHi -= 2;
      }
      if (mLo > mHi) {
        return false;
      }
      // The area is concave in n, so the least remaining area is at an endpoint.
      final long n;
      if (area(mLo).compareTo(area(mHi)) <= 0) {
        n = mLo;
        mLo += 2;
      } else {
        n = mHi;
        mHi -= 2;
      }
      final Z n2 = Z.valueOf(n).square();
      mOdd = mSquare.subtract(n2);
      mEven = Z.valueOf(mM).multiply(n).multiply2();
      mArea = mOdd.multiply(mEven).divide2();
      mHypotenuse = mSquare.add(n2);
      return true;
    }
  }

  private final PriorityQueue<Row> mRows = new PriorityQueue<>(Comparator.<Row, Z>comparing(r -> r.mArea).thenComparing(r -> r.mHypotenuse));
  private final int mSide;
  private long mM = 2;

  protected A121727(final int side) {
    mSide = side;
  }

  /** Construct the sequence. */
  public A121727() {
    this(1);
  }

  @Override
  public Z next() {
    // All unseen rows have area at least m*(m^2-1).
    while (mRows.isEmpty() || Z.valueOf(mM).square().subtract(1).multiply(mM).compareTo(mRows.peek().mArea) <= 0) {
      final Row row = new Row(mM++);
      if (row.advance()) {
        mRows.add(row);
      }
    }
    final Row row = mRows.remove();
    final Z result = mSide == 1 ? row.mHypotenuse : mSide == 2 ? row.mOdd.max(row.mEven) : row.mOdd.min(row.mEven);
    if (row.advance()) {
      mRows.add(row);
    }
    return result;
  }
}
