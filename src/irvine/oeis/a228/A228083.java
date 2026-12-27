package irvine.oeis.a228;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a010.A010061;

/**
 * A228083 Table of binary Self-numbers and their descendants; square array T(r,c), with row r&gt;=1, column c&gt;=1, read by antidiagonals.
 * @author Gregory Morse
 */
public class A228083 extends Sequence1 {

  private final A010061 mSelf = new A010061();
  private final List<Z> mRows = new ArrayList<>();
  private int mRow = 0;

  @Override
  public Z next() {
    if (mRow == mRows.size()) {
      mRows.add(mSelf.next());
      mRow = 0;
    }
    final Z t = mRows.get(mRow);
    mRows.set(mRow++, t.add(t.bitCount()));
    return t;
  }
}
