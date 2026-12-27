package irvine.oeis.a378;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A378175 Triangle T(n,k) read by rows in which n-th row lists in increasing order all multiplicative partitions mu of n (with factors &gt; 1) encoded as Product_{j in mu} prime(j); n&gt;=1, 1&lt;=k&lt;=A001055(n).
 * @author Gregory Morse
 */
public class A378175 extends Sequence1 {

  private final boolean mPad;
  private Iterator<Z> mRow = Collections.emptyIterator();
  private long mN = 0;

  /**
   * Construct the array with or without extra factors of one.
   * @param pad add enough factors of one to make the factor sum equal the row index
   */
  protected A378175(final boolean pad) {
    mPad = pad;
  }

  /** Construct the sequence. */
  public A378175() {
    this(false);
  }

  private static void collect(final List<Z> values, final long n, final long min, final long extra, final Z code) {
    if (n == 1) {
      values.add(extra >= 0 ? code.shiftLeft(Math.toIntExact(extra)) : code);
      return;
    }
    for (long d = min; d <= n / d; ++d) {
      if (n % d == 0) {
        collect(values, n / d, d, extra < 0 ? -1 : extra - d, code.multiply(Functions.PRIME.z(d)));
      }
    }
    collect(values, 1, n, extra < 0 ? -1 : extra - n, code.multiply(Functions.PRIME.z(n)));
  }

  /**
   * Compute the sorted prime encodings for one row.
   * @param n product of the factors
   * @param pad include factors of one so that their sum is n
   * @return the row values
   */
  public static List<Z> row(final long n, final boolean pad) {
    final List<Z> values = new ArrayList<>();
    collect(values, n, 2, pad ? n : -1, Z.ONE);
    Collections.sort(values);
    return values;
  }

  @Override
  public Z next() {
    if (!mRow.hasNext()) {
      mRow = row(++mN, mPad).iterator();
    }
    return mRow.next();
  }
}
