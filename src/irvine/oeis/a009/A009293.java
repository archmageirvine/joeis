package irvine.oeis.a009;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.PriorityQueue;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A009293 If a, b in sequence, so is a*b+1.
 * @author Sean A. Irvine
 */
public class A009293 extends Sequence1 {

  private static final class Row {
    private final Z mFactor;
    private int mIndex;
    private Z mValue;

    private Row(final Z factor, final int index) {
      mFactor = factor;
      mIndex = index;
      mValue = factor.square();
    }
  }

  private final ArrayList<Z> mTerms = new ArrayList<>();
  private final PriorityQueue<Row> mRows = new PriorityQueue<>(Comparator.comparing(r -> r.mValue));

  protected long add() {
    return 1;
  }

  @Override
  public Z next() {
    // Merge the increasing rows a(i)*a(j), j >= i, retaining just one product per row.
    final Z t = mRows.isEmpty() ? Z.TWO : mRows.element().mValue.add(add());
    mRows.add(new Row(t, mTerms.size()));
    mTerms.add(t);
    while (mRows.element().mValue.add(add()).equals(t)) {
      final Row row = mRows.remove();
      row.mValue = row.mFactor.multiply(mTerms.get(++row.mIndex));
      mRows.add(row);
    }
    return t;
  }
}
