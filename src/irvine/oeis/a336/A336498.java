package irvine.oeis.a336;

import java.util.Arrays;
import java.util.stream.IntStream;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A336498 Irregular triangle read by rows where T(n,k) is the number of divisors of n! with k prime factors, counted with multiplicity.
 * @author Gregory Morse
 */
public class A336498 extends AbstractSequence {

  /** Source of the exponent bounds. */
  protected enum Source {
    /** Integer. */
    NUMBER,
    /** Factorial. */
    FACTORIAL,
    /** Superprimorial. */
    SUPERPRIMORIAL
  }

  private final FactorSequence mFactorial = new FactorSequence();
  private final Source mSource;
  private final boolean mDistinct;
  private int mN;
  private Z[] mRow = new Z[0];
  private int mK = 0;

  /** Construct the sequence. */
  public A336498() {
    this(0, Source.FACTORIAL, false);
  }

  /**
   * Construct the triangle.
   * @param offset first row and sequence index
   * @param source source of exponent bounds
   * @param distinct require distinct positive exponents
   */
  protected A336498(final int offset, final Source source, final boolean distinct) {
    super(offset);
    mSource = source;
    mDistinct = distinct;
    mN = offset;
  }

  private int[] bounds(final int n) {
    if (mSource == Source.SUPERPRIMORIAL) {
      return IntStream.rangeClosed(1, n).toArray();
    }
    final FactorSequence f = Jaguar.factor(Math.max(1, n));
    final FactorSequence fs = mSource == Source.NUMBER ? f : mFactorial.merge(f);
    return Arrays.stream(fs.toZArray()).mapToInt(fs::getExponent).sorted().toArray();
  }

  private Z[] row(final int[] caps) {
    final int size = 1 + Arrays.stream(caps).sum();
    final Z[] row = new Z[size];
    Arrays.fill(row, Z.ZERO);
    row[0] = Z.ONE;
    if (mDistinct && caps.length > 0) {
      final Z[][] counts = new Z[caps.length + 1][size];
      for (final Z[] c : counts) {
        Arrays.fill(c, Z.ZERO);
      }
      counts[0][0] = Z.ONE;
      int eligible = 0;
      for (int e = caps[caps.length - 1]; e > 0; --e) {
        while (eligible < caps.length && caps[caps.length - 1 - eligible] >= e) {
          ++eligible;
        }
        // Of the eligible primes, j have already taken larger exponents.
        for (int j = eligible - 1; j >= 0; --j) {
          for (int k = e; k < size; ++k) {
            final Z add = counts[j][k - e].multiply(eligible - j);
            counts[j + 1][k] = counts[j + 1][k].add(add);
            row[k] = row[k].add(add);
          }
        }
      }
    } else {
      for (final int cap : caps) {
        for (int k = size - 1; k > 0; --k) {
          for (int e = 1; e <= Math.min(k, cap); ++e) {
            row[k] = row[k].add(row[k - e]);
          }
        }
      }
    }
    return row;
  }

  @Override
  public Z next() {
    if (mK == mRow.length) {
      mRow = row(bounds(mN++));
      mK = 0;
    }
    return mRow[mK++];
  }
}
