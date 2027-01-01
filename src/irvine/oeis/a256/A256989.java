package irvine.oeis.a256;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a213.A213714;

/**
 * A256989 One-based column index of n in array A256995.
 * @author Gregory Morse
 */
public class A256989 extends Sequence1 {

  private final List<Z> mValues = new ArrayList<>();
  private long mRow;

  protected Z value(final long row, final Z previous) {
    return previous == null ? Z.ONE : previous.add(1);
  }

  @Override
  public Z next() {
    if (mValues.isEmpty()) {
      mValues.add(Z.ZERO);
      return Z.ZERO;
    }
    final int k = (int) A213714.inverse(mValues.size() + 1L);
    final Z v = k == 0 ? value(++mRow, null) : value(mRow, mValues.get(k - 1));
    mValues.add(v);
    return v;
  }
}
