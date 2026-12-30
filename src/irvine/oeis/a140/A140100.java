package irvine.oeis.a140;

import java.util.HashSet;
import java.util.Set;
import java.util.function.LongBinaryOperator;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A140100 Start with Y(0)=0, X(1)=1, Y(1)=2. For n &gt; 1, choose least positive integers Y(n) &gt; X(n) such that neither Y(n) nor X(n) appear in {Y(k), 1 &lt;= k &lt; n} or {X(k), 1 &lt;= k &lt; n} and such that Y(n) - X(n) does not appear in {Y(k) - X(k), 1 &lt;= k &lt; n} or {Y(k) + X(k), 1 &lt;= k &lt; n}; sequence gives X(n) (for Y(n) see A140101).
 * @author Gregory Morse
 */
public class A140100 extends AbstractSequence {

  private final Set<Long> mY = new HashSet<>();
  private final Set<Long> mSums = new HashSet<>();
  private final LongBinaryOperator mSelect;
  private long mX = 0;
  private long mDiff = 0;
  private boolean mZero;

  /**
   * Construct a projection of the complementary pairs.
   * @param offset first index
   * @param select function of x and y
   */
  protected A140100(final int offset, final LongBinaryOperator select) {
    super(offset);
    mZero = offset == 0;
    mSelect = select;
  }

  /** Construct the sequence. */
  public A140100() {
    this(1, (x, y) -> x);
  }

  @Override
  public Z next() {
    if (mZero) {
      mZero = false;
      return Z.ZERO;
    }
    // Both least unused values increase, so their sum y is new
    // and is the smallest possible y.
    while (mY.remove(++mX)) {
      // Skip earlier y values.
    }
    while (mSums.remove(++mDiff)) {
      // Skip earlier sums.
    }
    final long y = mX + mDiff;
    mY.add(y);
    mSums.add(mX + y);
    return Z.valueOf(mSelect.applyAsLong(mX, y));
  }
}
