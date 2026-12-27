package irvine.oeis.a379;

import java.util.ArrayList;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a000.A000002;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A379046 Rectangular array read by descending antidiagonals: the Type 1 runlength index array of A000002 (the Kolakoski sequence); see Comments.
 * @author Gregory Morse
 */
public class A379046 extends UpperLeftTriangle {

  private final Sequence mSeq;
  private final boolean mLast;
  private final ArrayList<Z> mValues = new ArrayList<>();
  private final ArrayList<ArrayList<Z>> mIndices = new ArrayList<>();
  private long mN = 0;

  protected A379046(final Sequence seq, final boolean last) {
    super(1, 0, 0, -1);
    mSeq = seq;
    mLast = last;
  }

  private void step() {
    final Z v = mSeq.next();
    Z index = Z.valueOf(++mN);
    for (int k = 0; k < mValues.size(); ++k) {
      final ArrayList<Z> row = mIndices.get(k);
      if (!v.equals(mValues.get(k))) {
        mValues.set(k, v);
        row.add(index);
        return;
      }
      // A repeated value passes to the next row. In type 2 the earlier index passes instead.
      if (mLast) {
        index = row.set(row.size() - 1, index);
      }
    }
    mValues.add(v);
    final ArrayList<Z> row = new ArrayList<>();
    row.add(index);
    mIndices.add(row);
  }

  @Override
  public Z matrixElement(final int i, final int j) {
    // In type 2 a run must have ended before its last index can be returned.
    while (i >= mIndices.size() || mIndices.get(i).size() <= j + (mLast ? 1 : 0)) {
      step();
    }
    return mIndices.get(i).get(j);
  }

  /** Construct the sequence. */
  public A379046() {
    this(new A000002(), false);
  }
}
