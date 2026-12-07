package irvine.oeis.cons;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Transcendental signature sequence, ordered by polynomial evaluation.
 * @author Gregory Morse
 */
public class TranscendentalSignatureSequence extends Sequence1 {
  private static final class Entry {
    private final CR mPrefix;
    private final CR mValue;
    private final int mDegree;
    private final long mConstant;

    private Entry(final CR prefix, final CR power, final int degree, final long constant) {
      mPrefix = prefix;
      mValue = prefix.add(power);
      mDegree = degree;
      mConstant = constant;
    }
  }

  private final CR mBase;
  private final List<CR> mPowers = new ArrayList<>();
  private final PriorityQueue<Entry> mQueue = new PriorityQueue<>((a, b) -> a == b ? 0 : a.mValue.compareTo(b.mValue));
  private boolean mFirst = true;

  /**
   * Construct the sequence.
   * @param base transcendental number greater than one
   */
  public TranscendentalSignatureSequence(final CR base) {
    mBase = base;
    mPowers.add(CR.ONE);
    mQueue.add(new Entry(CR.ZERO, CR.ONE, 0, 1));
  }

  private CR power(final int degree) {
    while (mPowers.size() <= degree) {
      mPowers.add(mPowers.get(mPowers.size() - 1).multiply(mBase));
    }
    return mPowers.get(degree);
  }

  @Override
  public Z next() {
    if (mFirst) {
      mFirst = false;
      return Z.ONE;
    }
    // Subtracting the common all-ones polynomial at each finite degree
    // reduces the limit to polynomials with nonnegative coefficients.
    final Entry p = mQueue.remove();
    final int last = p.mDegree;
    final int constantStep = last == 0 ? 1 : 0;
    // Treat a polynomial as a sorted list of monomial degrees. Its
    // two successors append the last degree or increase the last degree.
    mQueue.add(new Entry(p.mValue, power(last), last, p.mConstant + constantStep));
    mQueue.add(new Entry(p.mPrefix, power(last + 1), last + 1, p.mConstant - constantStep));
    return Z.valueOf(p.mConstant + 1);
  }
}
