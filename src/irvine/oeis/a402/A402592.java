package irvine.oeis.a402;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.UnionSequence;
import irvine.oeis.a002.A002182;
import irvine.oeis.a002.A002378;

/**
 * A402592 Positions of records in A394694, where A394694 is the number of occurrences of n in triangle A081493.
 * @author Gregory Morse
 */
public class A402592 extends Sequence1 {

  private final UnionSequence mCandidates = new UnionSequence(new A002378(), new A002182());
  private final boolean mPositions;
  private Z mMax = Z.ZERO;

  /**
   * Construct the sequence.
   * @param positions return record positions instead of values
   */
  protected A402592(final boolean positions) {
    mPositions = positions;
  }

  /** Construct the sequence. */
  public A402592() {
    this(true);
  }

  @Override
  public Z next() {
    // n-1 = j*(i-1), j <= i: one per unordered factor pair, plus
    // the reversed pair for consecutive factors. Otherwise a record
    // requires a new divisor-count record at n-1.
    while (true) {
      final Z m = mCandidates.next();
      final Z pairs = m.isZero() ? Z.ZERO : Functions.SIGMA0.z(m).add(1).divide2();
      final Z count = m.multiply(4).add(1).isSquare() ? pairs.add(1) : pairs;
      if (count.compareTo(mMax) > 0) {
        mMax = count;
        return mPositions ? m.add(1) : count;
      }
    }
  }
}
