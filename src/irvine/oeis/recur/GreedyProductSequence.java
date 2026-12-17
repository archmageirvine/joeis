package irvine.oeis.recur;

import java.util.ArrayList;
import java.util.Collections;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;

/**
 * Increasing greedy sequences avoiding shifted products of earlier terms.
 * @author Gregory Morse
 */
public class GreedyProductSequence extends Sequence1 implements DirectSequence {

  private final ArrayList<Z> mTerms = new ArrayList<>();
  private final int mShift;
  private final boolean mSquares;
  private int mN = 0;

  /**
   * Construct the sequence.
   * @param first first term
   * @param second second term
   * @param shift amount added to each forbidden product
   * @param squares whether to exclude products with equal factors
   */
  protected GreedyProductSequence(final int first, final int second, final int shift, final boolean squares) {
    mTerms.add(Z.valueOf(first));
    mTerms.add(Z.valueOf(second));
    mShift = shift;
    mSquares = squares;
  }

  private boolean forbidden(final Z n) {
    // Test complementary divisors instead of storing all future products.
    for (final Z d : Jaguar.factor(n).divisors()) {
      final Z e = n.divide(d);
      if (d.compareTo(e) <= (mSquares ? 0 : -1) && Collections.binarySearch(mTerms, d) >= 0 && Collections.binarySearch(mTerms, e) >= 0) {
        return true;
      }
    }
    return false;
  }

  @Override
  public Z a(final long n) {
    final int index = Math.toIntExact(n) - 1;
    while (mTerms.size() <= index) {
      Z t = mTerms.get(mTerms.size() - 1);
      do {
        t = t.add(1);
      } while (forbidden(t.subtract(mShift)));
      mTerms.add(t);
    }
    return mTerms.get(index);
  }

  @Override
  public Z a(final Z n) {
    return a(n.intValueExact());
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
