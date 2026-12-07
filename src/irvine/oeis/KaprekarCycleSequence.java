package irvine.oeis;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import irvine.math.z.KaprekarMap;
import irvine.math.z.Z;

/**
 * Sorted elements or least representatives of Kaprekar cycles.
 * @author Gregory Morse
 */
public class KaprekarCycleSequence extends Sequence1 {

  private final int mBase;
  private final int mPeriod;
  private final boolean mMinima;
  private final boolean mLength;
  private int mDigits = 0;
  private Iterator<Term> mTerms = Collections.emptyIterator();

  private static final class Term implements Comparable<Term> {
    private final Z mValue;
    private final int mLength;

    private Term(final Z value, final int length) {
      mValue = value;
      mLength = length;
    }

    @Override
    public int compareTo(final Term other) {
      return mValue.compareTo(other.mValue);
    }
  }

  /**
   * Construct the projection of the chosen cycles.
   * @param base radix
   * @param period exact period if positive, all periods if zero, nontrivial cycles if negative
   * @param minima only output the least member of each cycle
   * @param length output cycle lengths instead of the selected numbers
   */
  public KaprekarCycleSequence(final int base, final int period, final boolean minima, final boolean length) {
    mBase = base;
    mPeriod = period;
    mMinima = minima;
    mLength = length;
  }

  @Override
  public Z next() {
    while (!mTerms.hasNext()) {
      final List<Term> terms = new ArrayList<>();
      for (final List<Z> cycle : KaprekarMap.cycles(mBase, ++mDigits)) {
        final int size = cycle.size();
        if (mPeriod == 0 || mPeriod == size || (mPeriod < 0 && size > 1)) {
          if (mMinima) {
            terms.add(new Term(Collections.min(cycle), size));
          } else {
            for (final Z t : cycle) {
              terms.add(new Term(t, size));
            }
          }
        }
      }
      Collections.sort(terms);
      mTerms = terms.iterator();
    }
    final Term term = mTerms.next();
    return mLength ? Z.valueOf(term.mLength) : term.mValue;
  }
}
