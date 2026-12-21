package irvine.oeis.triangle;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.stream.Stream;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Sorted divisors appearing as digit substrings of the row index.
 * @author Gregory Morse
 */
public class SubstringDivisorTriangle extends Sequence1 {
  private final int mBase;
  private Z mN = Z.ZERO;
  private Iterator<Z> mRow = Collections.emptyIterator();

  /**
   * Construct the triangle.
   * @param base digit base
   */
  protected SubstringDivisorTriangle(final int base) {
    mBase = base;
  }

  private static Stream<Z> matches(final Z n, final int base) {
    final String digits = n.toString(base);
    return Arrays.stream(Jaguar.factor(n).divisorsSorted()).filter(d -> digits.contains(d.toString(base)));
  }

  /**
   * Sum one row.
   * @param n positive row index
   * @param base digit base
   * @return the sum of qualifying divisors
   */
  public static Z sum(final long n, final int base) {
    return matches(Z.valueOf(n), base).reduce(Z.ZERO, Z::add);
  }

  @Override
  public Z next() {
    if (!mRow.hasNext()) {
      mN = mN.add(1);
      mRow = matches(mN, mBase).iterator();
    }
    return mRow.next();
  }
}
