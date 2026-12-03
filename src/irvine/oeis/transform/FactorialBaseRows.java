package irvine.oeis.transform;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.AbstractSequence;

/**
 * Digits of successive integers in factorial base, read row by row.
 * @author Gregory Morse
 */
public class FactorialBaseRows extends AbstractSequence {

  private final boolean mReverse;
  private Iterator<Z> mDigits = Collections.emptyIterator();
  private Z mN = Z.NEG_ONE;

  /**
   * Construct the transform.
   * @param offset first sequence index
   * @param reverse whether to give the least significant digit first
   */
  public FactorialBaseRows(final int offset, final boolean reverse) {
    super(offset);
    mReverse = reverse;
  }

  @Override
  public Z next() {
    while (!mDigits.hasNext()) {
      mN = mN.add(1);
      final List<Z> digits = ZUtils.factorialBaseList(mN);
      if (mReverse) {
        Collections.reverse(digits);
      }
      mDigits = digits.isEmpty() ? Collections.singletonList(Z.ZERO).iterator() : digits.iterator();
    }
    return mDigits.next();
  }
}
