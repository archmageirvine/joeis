package irvine.oeis.a353;

import java.util.ArrayList;
import java.util.List;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A353840 Trajectory of the partition run-sum transformation of n, using Heinz numbers.
 * @author Gregory Morse
 */
public class A353840 extends Sequence1 {

  private final A353832 mTransform = new A353832();
  private long mN;
  private List<Z> mRow = new ArrayList<>();
  private int mK;

  protected List<Z> trajectory() {
    Z t = Z.valueOf(++mN);
    final List<Z> row = new ArrayList<>();
    row.add(t);
    while (!Predicates.SQUARE_FREE.is(t)) {
      t = mTransform.a(t);
      row.add(t);
    }
    return row;
  }

  @Override
  public Z next() {
    if (mK == mRow.size()) {
      mRow = trajectory();
      mK = 0;
    }
    return mRow.get(mK++);
  }
}
