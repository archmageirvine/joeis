package irvine.oeis.base;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Rows of factorization statistics for the highly composite numbers.
 * @author Gregory Morse
 */
public class HighlyCompositeFactorizationArray extends Sequence1 {

  /** Statistics to emit. */
  public enum Mode {
    /** Exponents of the prime factors, in order of increasing prime. */
    EXPONENTS,
    /** Exponents greater than one. */
    REPEATED_EXPONENTS,
    /** Distinct prime factors, in increasing order. */
    PRIMES,
    /** Indices of the primorial factors, in increasing order. */
    PRIMORIALS,
    /** Successive quotients on dividing by the radical, from the input through one. */
    RADICAL_QUOTIENTS
  }

  private final HighlyCompositeNumbers mNumbers = new HighlyCompositeNumbers();
  private final Mode mMode;
  private List<Z> mRow = List.of();
  private int mPosition = 0;

  /**
   * Construct the array.
   * @param mode the statistic for each row
   */
  protected HighlyCompositeFactorizationArray(final Mode mode) {
    mMode = mode;
  }

  static List<Z> row(final Z input, final Mode mode) {
    final FactorSequence fs = Jaguar.factor(input);
    final Z[] primes = fs.toZArray();
    final int[] exponents = new int[primes.length];
    for (int j = 0; j < exponents.length; ++j) {
      exponents[j] = fs.getExponent(primes[j]);
    }
    final List<Z> row = new ArrayList<>();
    switch (mode) {
      case PRIMES:
        row.addAll(List.of(primes));
        break;
      case EXPONENTS:
      case REPEATED_EXPONENTS:
        for (final int e : exponents) {
          if (e > 1 || mode == Mode.EXPONENTS) {
            row.add(Z.valueOf(e));
          }
        }
        break;
      case PRIMORIALS:
        int next = 0;
        for (int k = exponents.length; k > 0; --k) {
          for (; next < exponents[k - 1]; ++next) {
            row.add(Z.valueOf(k));
          }
        }
        Collections.reverse(row);
        break;
      default:
        row.add(input);
        Z value = input;
        for (int e = 0; !Z.ONE.equals(value); ++e) {
          for (int k = 0; k < exponents.length && exponents[k] > e; ++k) {
            value = value.divide(primes[k]);
          }
          row.add(value);
        }
        break;
    }
    return row.isEmpty() ? List.of(Z.ZERO) : row;
  }

  @Override
  public Z next() {
    if (mPosition == mRow.size()) {
      mRow = row(mNumbers.next(), mMode);
      mPosition = 0;
    }
    return mRow.get(mPosition++);
  }
}
