package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Partitions admitting distinct representatives from the divisors or
 * prime divisors of their parts.
 * @author Gregory Morse
 */
public class DivisorChoicePartitions extends Sequence0 {

  /** Conditions on the number of possible sets of representatives. */
  public enum Mode {
    /** At least one set. */
    ANY,
    /** No set. */
    NONE,
    /** Exactly one set. */
    UNIQUE,
    /** More than one set. */
    MULTIPLE
  }

  private final List<int[]> mChoices = new ArrayList<>();
  private final boolean mPrime;
  private final int mMin;
  private final Mode mMode;
  private int[] mParts;
  private long[] mSeen;
  private long mStamp;

  /**
   * Construct the sequence.
   * @param prime restrict choices to primes
   * @param min minimum part
   * @param mode condition on representative sets
   */
  protected DivisorChoicePartitions(final boolean prime, final int min, final Mode mode) {
    mPrime = prime;
    mMin = min;
    mMode = mode;
  }

  // Extend a matching by one part, reassigning earlier choices as necessary.
  private boolean augment(final int part, final int[] owner) {
    for (final int d : mChoices.get(part)) {
      if (mSeen[d] != mStamp) {
        mSeen[d] = mStamp;
        if (owner[d] == 0 || augment(owner[d], owner)) {
          owner[d] = part;
          return true;
        }
      }
    }
    return false;
  }

  private boolean accept(final int length, final int[] owner) {
    if (mMode == Mode.UNIQUE || mMode == Mode.MULTIPLE) {
      // Any unused eligible divisor can replace its part's representative,
      // producing a different set, irrespective of how many matchings exist.
      for (int j = 0; j < length; ++j) {
        for (final int d : mChoices.get(mParts[j])) {
          if (owner[d] == 0) {
            return mMode == Mode.MULTIPLE;
          }
        }
      }
      return mMode == Mode.UNIQUE;
    }
    return true;
  }

  private Z count(final int remaining, final int min, final int depth, final int[] owner) {
    if (remaining == 0) {
      return accept(depth, owner) ? Z.ONE : Z.ZERO;
    }
    Z sum = Z.ZERO;
    for (int v = min; v <= remaining; ++v) {
      if (v > remaining / 2 && v != remaining) {
        continue;
      }
      final int[] next = owner.clone();
      ++mStamp;
      if (augment(v, next)) {
        mParts[depth] = v;
        sum = sum.add(count(remaining - v, v, depth + 1, next));
      }
    }
    return sum;
  }

  @Override
  public Z next() {
    final int n = mChoices.size();
    if (n == 0) {
      mChoices.add(new int[0]);
    } else {
      final Z[] choices = mPrime ? Jaguar.factor(n).toZArray() : Jaguar.factor(n).divisors();
      final int[] divisors = new int[choices.length];
      for (int k = 0; k < choices.length; ++k) {
        divisors[k] = choices[k].intValueExact();
      }
      mChoices.add(divisors);
    }
    mParts = new int[n];
    mSeen = new long[n + 1];
    mStamp = 0;
    final Z result = count(n, mMin, 0, new int[n + 1]);
    if (mMode != Mode.NONE) {
      return result;
    }
    final Z total = Functions.PARTITIONS.z(n);
    return (mMin == 2 && n > 0 ? total.subtract(Functions.PARTITIONS.z(n - 1)) : total).subtract(result);
  }
}
