package irvine.oeis.base;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * Statistics of trajectories under the sum of proper unitary divisors.
 * @author Gregory Morse
 */
public class UnitaryDivisorOrbit extends LambdaSequence {

  /** Orbit statistic and terminal convention. */
  protected enum Mode {
    CYCLE_WITH_ONE, TOTAL_WITH_ZERO, TRANSIENT_WITH_ZERO,
    TOTAL_WITH_ONE, TRANSIENT_WITH_ONE, START_CYCLE
  }

  private static final class Summary {
    private final int mTransient;
    private final int mCycle;

    private Summary(final int transientLength, final int cycleLength) {
      mTransient = transientLength;
      mCycle = cycleLength;
    }

    private Z statistic(final Mode mode) {
      final boolean terminates = mCycle == 0;
      switch (mode) {
        case CYCLE_WITH_ONE:
          return Z.valueOf(terminates ? 1 : mCycle);
        case TOTAL_WITH_ZERO:
          return Z.valueOf(mTransient + (terminates ? 1L : mCycle));
        case TRANSIENT_WITH_ZERO:
          return Z.valueOf(mTransient);
        case TOTAL_WITH_ONE:
          return Z.valueOf(mTransient + (long) mCycle);
        case TRANSIENT_WITH_ONE:
          return Z.valueOf(terminates ? mTransient - 1L : mTransient);
        default:
          return Z.valueOf(mTransient == 0 ? mCycle : 0);
      }
    }
  }

  private static final class Orbits {
    private final Map<Z, Summary> mSummaries = new HashMap<>();

    private Orbits() {
      mSummaries.put(Z.ZERO, new Summary(0, 0));
    }

    private Summary get(final Z start) {
      final ArrayList<Z> path = new ArrayList<>();
      final Map<Z, Integer> position = new HashMap<>();
      Z n = start;
      Summary summary = mSummaries.get(n);
      while (summary == null) {
        final Integer first = position.putIfAbsent(n, path.size());
        if (first != null) {
          summary = new Summary(0, path.size() - first);
          for (int k = path.size() - 1; k >= first; --k) {
            mSummaries.put(path.remove(k), summary);
          }
        } else {
          path.add(n);
          n = step(n);
          summary = mSummaries.get(n);
        }
      }
      for (int k = path.size() - 1; k >= 0; --k) {
        summary = new Summary(summary.mTransient + 1, summary.mCycle);
        mSummaries.put(path.get(k), summary);
      }
      return summary;
    }
  }

  /**
   * Choose the statistic of each orbit.
   * @param mode statistic
   */
  protected UnitaryDivisorOrbit(final Mode mode) {
    this(mode, new Orbits());
  }

  private UnitaryDivisorOrbit(final Mode mode, final Orbits orbits) {
    super(1, n -> orbits.get(Z.valueOf(n)).statistic(mode));
  }

  /**
   * Sum the proper unitary divisors of a positive integer.
   * @param n positive integer
   * @return next orbit value
   */
  public static Z step(final Z n) {
    return Functions.USIGMA1.z(n).subtract(n);
  }
}
