package irvine.oeis;

import java.util.Arrays;
import java.util.function.BiPredicate;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;

/**
 * Counts partitions whose allowed parts are selected from the divisors of the total.
 * @author Gregory Morse
 */
public class PartDivisorPartitions extends AbstractSequence {
  /** Allowed multiplicities of the selected divisors. */
  public enum Multiplicity {
    /** Arbitrary nonnegative multiplicities. */
    UNRESTRICTED,
    /** Multiplicity at most one for every divisor. */
    DISTINCT,
    /** Multiplicity at most one for the divisor 1. */
    SINGLE_ONE,
    /** Positive multiplicities must be at least two. */
    REPEATED
  }

  private final BiPredicate<Integer, Integer> mAllowed;
  private final Multiplicity mMode;
  private int mN;

  /**
   * Construct the sequence.
   * @param offset first integer to partition
   * @param allowed allowed divisors, as a predicate of total and divisor
   * @param mode restrictions on multiplicity
   */
  public PartDivisorPartitions(final int offset, final BiPredicate<Integer, Integer> allowed, final Multiplicity mode) {
    super(offset);
    mAllowed = allowed;
    mMode = mode;
    mN = offset - 1;
  }

  /**
   * Add an unbounded part size to a counting polynomial.
   * @param row coefficients indexed by total
   * @param part part size
   */
  public static void addUnrestricted(final Z[] row, final int part) {
    for (int n = part; n < row.length; ++n) {
      row[n] = row[n].add(row[n - part]);
    }
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    final Z[] counts = new Z[mN + 1];
    Arrays.fill(counts, Z.ZERO);
    counts[0] = Z.ONE;
    int reach = 0;
    for (final Z divisor : Jaguar.factor(mN).divisorsSorted()) {
      final int part = divisor.intValueExact();
      if (!mAllowed.test(mN, part)) {
        continue;
      }
      if (mMode == Multiplicity.DISTINCT || mMode == Multiplicity.SINGLE_ONE && part == 1) {
        reach = (int) Math.min(mN, (long) reach + part);
        for (int n = reach; n >= part; --n) {
          counts[n] = counts[n].add(counts[n - part]);
        }
      } else if (mMode == Multiplicity.REPEATED) {
        // 1 + x^(2d) + x^(3d) + ... = (1 + x^(3d))/(1 - x^(2d)).
        if (part <= mN / 2) {
          addUnrestricted(counts, 2 * part);
        }
        if (part <= mN / 3) {
          for (int n = mN; n >= 3 * part; --n) {
            counts[n] = counts[n].add(counts[n - 3 * part]);
          }
        }
      } else {
        addUnrestricted(counts, part);
      }
    }
    return counts[mN];
  }
}
