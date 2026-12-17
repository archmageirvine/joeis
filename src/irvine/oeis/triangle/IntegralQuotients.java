package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Positive m for which a multiple of mn divided by n plus or minus m is integral.
 * @author Gregory Morse
 */
public class IntegralQuotients extends AbstractSequence {

  private final boolean mDifference;
  private long mN;
  private Iterator<Z> mRow = Collections.emptyIterator();

  /**
   * Construct the array.
   * @param difference use the difference instead of the sum
   */
  public IntegralQuotients(final boolean difference) {
    super(difference ? 1 : 2);
    mDifference = difference;
    mN = getOffset() - 1;
  }

  /**
   * Return the positive solutions in increasing order.
   * @param n fixed parameter
   * @param multiplier numerator multiplier
   * @param difference use the difference, including m = n by convention
   * @return row of solutions
   */
  public static List<Z> row(final long n, final int multiplier, final boolean difference) {
    // The absolute denominator must divide multiplier * n^2.
    final Z[] divisors = Jaguar.factor(Z.valueOf(n).square().multiply(multiplier)).divisorsSorted();
    final List<Z> row = new ArrayList<>();
    if (difference) {
      for (int j = divisors.length - 1; j >= 0; --j) {
        if (divisors[j].compareTo(Z.valueOf(n)) < 0) {
          row.add(Z.valueOf(n).subtract(divisors[j]));
        }
      }
      row.add(Z.valueOf(n));
    }
    for (final Z d : divisors) {
      if (difference) {
        row.add(d.add(n));
      } else if (d.compareTo(Z.valueOf(n)) > 0) {
        row.add(d.subtract(n));
      }
    }
    return row;
  }

  @Override
  public Z next() {
    if (!mRow.hasNext()) {
      mRow = row(++mN, 1, mDifference).iterator();
    }
    return mRow.next();
  }
}
