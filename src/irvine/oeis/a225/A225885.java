package irvine.oeis.a225;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A225885 Square numbers that remain square when their most-significant (or leftmost) digit is removed.
 * @author Gregory Morse
 */
public class A225885 extends Sequence1 {
  private final int mFirstPrefix;
  private final int mLastPrefix;
  private Z mScale = Z.ONE;
  private Iterator<Z> mSquares = Collections.emptyIterator();

  /** Construct the sequence. */
  public A225885() {
    this(1, 9);
  }

  /**
   * Choose the range of prefixes that are removed.
   * @param firstPrefix smallest prefix
   * @param lastPrefix largest prefix
   */
  protected A225885(final int firstPrefix, final int lastPrefix) {
    mFirstPrefix = firstPrefix;
    mLastPrefix = lastPrefix;
  }

  private Iterator<Z> squares() {
    final Set<Z> result = new TreeSet<>();
    for (int p = mFirstPrefix; p <= mLastPrefix; ++p) {
      final Z difference = mScale.multiply(p);
      // If x^2 is the square and y^2 its suffix, then
      // (x-y)(x+y) = prefix*scale and 0 <= y^2 < scale.
      for (final Z a : Jaguar.factor(difference).divisors()) {
        final Z b = difference.divide(a);
        final Z delta = b.subtract(a);
        if (delta.signum() >= 0 && delta.isEven() && delta.divide2().square().compareTo(mScale) < 0) {
          result.add(a.add(b).divide2().square());
        }
      }
    }
    mScale = mScale.multiply(10);
    return result.iterator();
  }

  @Override
  public Z next() {
    while (!mSquares.hasNext()) {
      mSquares = squares();
    }
    return mSquares.next();
  }
}
