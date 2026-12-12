package irvine.oeis;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.partition.SignatureFactorizations;
import irvine.math.z.Z;

/**
 * Factorization counts and least representatives of prime signatures.
 * @author Gregory Morse
 */
public class FactorizationImageSequence extends Sequence1 {

  /** The requested order and output. */
  public enum Mode {
    /** Distinct attainable counts, in increasing order. */
    IMAGE,
    /** Least integer attaining each count, in increasing order of the counts. */
    LEAST,
    /** Least integers attaining new counts in numerical order. */
    FIRST,
    /** Positions of record counts. */
    RECORD
  }

  private static final class State {
    private final Z mCount;
    private final Z mValue;
    private final int[] mExponents;

    private State(final Z count, final Z value, final int[] exponents) {
      mCount = count;
      mValue = value;
      mExponents = exponents;
    }
  }

  private final SignatureFactorizations mCounter;
  private final Mode mMode;
  private final PriorityQueue<State> mQueue;
  private final Set<Z> mSeen = new HashSet<>();
  private Z mLast = Z.ZERO;

  /**
   * Construct the factorization statistic.
   * @param distinct true if no factor is repeated
   * @param mode order and output
   */
  public FactorizationImageSequence(final boolean distinct, final Mode mode) {
    mMode = mode;
    mCounter = new SignatureFactorizations(distinct);
    final Comparator<State> byValue = Comparator.comparing(s -> s.mValue);
    mQueue = new PriorityQueue<>(byCount()
      ? Comparator.<State, Z>comparing(s -> s.mCount).thenComparing(byValue) : byValue);
    mQueue.add(new State(Z.ONE, Z.ONE, new int[0]));
  }

  private boolean byCount() {
    return mMode == Mode.IMAGE || mMode == Mode.LEAST;
  }

  private void offer(final Z value, final int[] exponents) {
    mQueue.add(new State(mCounter.count(exponents), value, exponents));
  }

  private void expand(final State s) {
    final int k = s.mExponents.length;
    final int[] appended = Arrays.copyOf(s.mExponents, k + 1);
    appended[k] = 1;
    offer(s.mValue.multiply(Functions.PRIME.z(k + 1L)), appended);
    if (k > 0 && (k == 1 || s.mExponents[k - 1] < s.mExponents[k - 2])) {
      final int[] raised = s.mExponents.clone();
      ++raised[k - 1];
      offer(s.mValue.multiply(Functions.PRIME.z(k)), raised);
    }
  }

  @Override
  public Z next() {
    while (true) {
      // The prime signature has a unique parent: remove a final exponent 1,
      // or decrement its last exponent. Multiplying the largest factor of
      // any factorization by the added prime injects the old factorizations
      // into the new ones, preserving distinctness.
      final State s = mQueue.remove();
      expand(s);
      if (mMode == Mode.FIRST) {
        if (mSeen.add(s.mCount)) {
          return s.mValue;
        }
      } else if (s.mCount.compareTo(mLast) > 0) {
        mLast = s.mCount;
        return mMode == Mode.IMAGE ? s.mCount : s.mValue;
      }
    }
  }
}
