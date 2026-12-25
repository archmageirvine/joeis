package irvine.oeis.transform;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;

/**
 * Compare increasing query values to the neighboring terms of another sequence.
 * @author Gregory Morse
 */
public class IncreasingBrackets extends AbstractSequence {

  /** Selection from a bracket. */
  protected enum Mode {
    /** Greatest term not exceeding the query. */
    LOWER,
    /** Least term not below the query. */
    UPPER,
    /** Distance to the upper term. */
    DISTANCE_UP,
    /** Distance to the nearer term. */
    NEAREST
  }

  private final Sequence mQueries;
  private final Sequence mValues;
  private final Mode mMode;
  private Z mLower;
  private Z mUpper;

  /**
   * Construct the sequence using monotone queries and values.
   * @param offset first sequence index
   * @param queries query sequence
   * @param values comparison sequence
   * @param mode bracket projection
   * @param initialLower fallback when no comparison value precedes the query
   */
  protected IncreasingBrackets(final int offset, final Sequence queries, final Sequence values, final Mode mode, final Z initialLower) {
    super(offset);
    mQueries = queries;
    mValues = values;
    mMode = mode;
    mLower = initialLower;
    mUpper = mValues.next();
  }

  @Override
  public Z next() {
    final Z query = mQueries.next();
    while (mUpper.compareTo(query) < 0) {
      mLower = mUpper;
      mUpper = mValues.next();
    }
    switch (mMode) {
      case LOWER:
        return query.equals(mUpper) ? mUpper : mLower;
      case UPPER:
        return mUpper;
      case DISTANCE_UP:
        return mUpper.subtract(query);
      default:
        return mUpper.subtract(query).min(query.subtract(mLower).abs());
    }
  }
}
