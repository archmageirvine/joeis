package irvine.oeis.a275;

import java.util.Map;
import java.util.TreeMap;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a065.A065188;

/**
 * A275899 Following the successive antidiagonals in A065188, let the n-th queen appear in square (x(n),y(n)); sequence gives x(n).
 * @author Gregory Morse
 */
public class A275899 extends Sequence1 {

  private final A065188 mQueens = new A065188();
  private final TreeMap<Long, Long> mPending = new TreeMap<>();
  private long mColumn = 0;

  /**
   * Map the coordinates of a queen to a term.
   * @param x column
   * @param y row
   * @return the corresponding term
   */
  protected Z value(final long x, final long y) {
    return Z.valueOf(x);
  }

  @Override
  public Z next() {
    // At most one queen occupies each antidiagonal. An unseen column
    // has x + y >= mColumn + 2, since row indices start at one.
    while (mPending.isEmpty() || mPending.firstKey() > mColumn + 1) {
      final long y = mQueens.next().longValueExact();
      ++mColumn;
      mPending.put(mColumn + y, mColumn);
    }
    final Map.Entry<Long, Long> queen = mPending.pollFirstEntry();
    return value(queen.getValue(), queen.getKey() - queen.getValue());
  }
}
