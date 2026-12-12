package irvine.oeis;

import java.util.Arrays;
import java.util.function.IntPredicate;
import java.util.function.Predicate;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;

/**
 * Counts unordered multiplicative partitions subject to factor and length restrictions.
 * @author Gregory Morse
 */
public class RestrictedFactorizationSequence extends Sequence1 implements DirectSequence {

  private final Predicate<Z> mAllowed;
  private final IntPredicate mLength;
  private final boolean mDistinct;
  private long mN = 0;

  /**
   * Count factorizations using the selected divisors of the argument.
   * @param allowed allowed factors (all factors must also exceed 1)
   * @param distinct whether factors must be distinct
   * @param length allowed numbers of factors
   */
  public RestrictedFactorizationSequence(final Predicate<Z> allowed, final boolean distinct, final IntPredicate length) {
    mAllowed = allowed;
    mDistinct = distinct;
    mLength = length;
  }

  /**
   * Count factorizations without a restriction on their length.
   * @param allowed allowed factors
   * @param distinct whether factors must be distinct
   */
  public RestrictedFactorizationSequence(final Predicate<Z> allowed, final boolean distinct) {
    this(allowed, distinct, k -> true);
  }

  private Z count(final Z n, final Z[] choices, final int first, final int used) {
    if (first >= choices.length || choices[first].compareTo(n) > 0) {
      return Z.ZERO;
    }
    Z total = mLength.test(used + 1) && Arrays.binarySearch(choices, first, choices.length, n) >= 0 ? Z.ONE : Z.ZERO;
    // Choose a least factor. A nontrivial remainder is at least this factor.
    for (int k = first; k < choices.length; ++k) {
      final Z d = choices[k];
      final Z[] qr = n.divideAndRemainder(d);
      if (qr[0].compareTo(d) < 0) {
        break;
      }
      if (qr[1].isZero()) {
        total = total.add(count(qr[0], choices, mDistinct ? k + 1 : k, used + 1));
      }
    }
    return total;
  }

  @Override
  public Z a(final Z n) {
    if (n.isOne()) {
      return mLength.test(0) ? Z.ONE : Z.ZERO;
    }
    final Z[] choices = Arrays.stream(Jaguar.factor(n).divisorsSorted()).filter(d -> !d.isOne() && mAllowed.test(d)).toArray(Z[]::new);
    return count(n, choices, 0, 0);
  }

  @Override
  public Z a(final long n) {
    return a(Z.valueOf(n));
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
