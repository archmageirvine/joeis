package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.TreeSet;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.LongFunction;
import java.util.function.Predicate;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;

/**
 * Divisor-based arrays flattened by rows.
 * @author Gregory Morse
 */
public class DivisorRows extends AbstractSequence {

  private final LongFunction<Z[]> mRow;
  private long mN;
  private Z[] mValues = new Z[0];
  private int mPosition = 0;

  /**
   * Construct rows from their indices.
   * @param offset sequence offset
   * @param first first row index
   * @param row generator of one row
   */
  protected DivisorRows(final int offset, final long first, final LongFunction<Z[]> row) {
    super(offset);
    mN = first;
    mRow = row;
  }

  /**
   * Construct rows from an existing sequence.
   * @param offset sequence offset
   * @param source source sequence
   * @param row generator of one row from a source value
   */
  protected DivisorRows(final int offset, final Sequence source, final Function<Z, Z[]> row) {
    this(offset, 0, n -> row.apply(source.next()));
  }

  @Override
  public Z next() {
    while (mPosition == mValues.length) {
      mValues = mRow.apply(mN++);
      mPosition = 0;
    }
    return mValues[mPosition++];
  }

  protected static Z[] divisors(final long n) {
    return divisors(Z.valueOf(n));
  }

  protected static Z[] divisors(final Z n) {
    return Jaguar.factor(n).divisorsSorted();
  }

  protected static Z[] adjacent(final Z[] d, final BiFunction<Z, Z, Z> op) {
    final Z[] row = new Z[d.length - 1];
    for (int k = 0; k < row.length; ++k) {
      row[k] = op.apply(d[k], d[k + 1]);
    }
    return row;
  }

  protected static Z[] differences(final Z[] d, final int order) {
    final Z[] row = adjacent(d, (a, b) -> b.subtract(a));
    if (order != 0) {
      Arrays.sort(row);
      if (order < 0) {
        reverse(row);
      }
    }
    return row;
  }

  protected static Z[] proper(final Z[] d) {
    return Arrays.copyOf(d, d.length - 1);
  }

  protected static Z[] interior(final Z[] d, final boolean pad) {
    if (d.length < 3) {
      return pad ? new Z[] {Z.ZERO} : new Z[0];
    }
    return Arrays.copyOfRange(d, 1, d.length - 1);
  }

  protected static Z[] filter(final Z[] d, final Predicate<Z> predicate) {
    return Arrays.stream(d).filter(predicate).toArray(Z[]::new);
  }

  protected static Z[] reverse(final Z[] d) {
    for (int k = 0; k < d.length / 2; ++k) {
      final int j = d.length - 1 - k;
      final Z t = d[k];
      d[k] = d[j];
      d[j] = t;
    }
    return d;
  }

  protected static Z[] subsetSums(final Z[] d, final boolean full) {
    final TreeSet<Z> sums = new TreeSet<>();
    sums.add(Z.ZERO);
    for (int k = 0; k < d.length - (full ? 0 : 1); ++k) {
      final Z a = d[k];
      final Z[] shifted = sums.stream().map(a::add).toArray(Z[]::new);
      sums.addAll(Arrays.asList(shifted));
    }
    if (sums.size() > 1) {
      sums.remove(Z.ZERO);
    }
    return sums.toArray(new Z[0]);
  }

  protected static Z[] repeatRoot(final Z[] d) {
    if ((d.length & 1) == 0) {
      return d;
    }
    final Z[] row = Arrays.copyOf(d, d.length + 1);
    final int mid = d.length / 2;
    System.arraycopy(d, mid, row, mid + 1, d.length - mid);
    return row;
  }

  protected static Z[] nondivisors(final long n) {
    if (n <= 2) {
      return new Z[] {Z.ZERO};
    }
    final ArrayList<Z> row = new ArrayList<>();
    for (long k = 2; k < n; ++k) {
      if (n % k != 0) {
        row.add(Z.valueOf(k));
      }
    }
    return row.toArray(new Z[0]);
  }

  protected static Z[] differenceTriangle(final Z[] d) {
    final ArrayList<Z> row = new ArrayList<>();
    Z[] values = reverse(d);
    while (values.length > 0) {
      row.addAll(Arrays.asList(values));
      values = adjacent(values, (u, v) -> u.subtract(v).abs());
    }
    return row.toArray(new Z[0]);
  }

  protected static Z[] center(final Z[] d) {
    return Arrays.copyOfRange(d, (d.length - 1) / 2, d.length / 2 + 1);
  }

  protected static Z[] alternate(final Z[] d) {
    final Z[] row = new Z[d.length];
    for (int k = 0; k < d.length; ++k) {
      row[k] = d[(k & 1) == 0 ? k / 2 : d.length - 1 - k / 2];
    }
    return row;
  }

  protected static Z[] primesAndDivisors(final long n) {
    final Fast prime = new Fast();
    final TreeSet<Z> row = new TreeSet<>(Arrays.asList(divisors(n)));
    for (long p = 2; p <= n; p = prime.nextPrime(p)) {
      row.add(Z.valueOf(p));
    }
    return row.toArray(new Z[0]);
  }

  protected static Z[] sandwich(final long n, final Z[] d) {
    final Z[] row = new Z[2 * d.length - 1];
    for (int k = 0; k + 1 < d.length; ++k) {
      row[k] = d[k];
      row[row.length - 1 - k] = d[k];
    }
    row[d.length - 1] = Z.valueOf(n).multiply2();
    return row;
  }

  protected static Z[] signedOddRows(final long n) {
    final Z[] d = divisors(Z.valueOf(n).multiply2().add(1));
    for (int k = 0; k < d.length; ++k) {
      if (((n + d[k].mod(4) / 2) & 1) != 0) {
        d[k] = d[k].negate();
      }
    }
    return d;
  }

  protected static Z[] parity(final Z[] d, final boolean evenFirst, final boolean firstDown, final boolean secondDown) {
    final Z[] first = filter(d, k -> k.isEven() == evenFirst);
    final Z[] second = filter(d, k -> k.isEven() != evenFirst);
    final Z[] row = Arrays.copyOf(firstDown ? reverse(first) : first, d.length);
    System.arraycopy(secondDown ? reverse(second) : second, 0, row, first.length, second.length);
    return row;
  }
}
