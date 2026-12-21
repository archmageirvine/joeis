package irvine.oeis.transform;

import java.util.ArrayList;
import java.util.List;

import irvine.math.group.MatrixField;
import irvine.math.matrix.DefaultMatrix;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Lexicographic nonzero Hankel sequence with modular nonvanishing certificates.
 * @author Gregory Morse
 */
public class CertifiedNonzeroHankelSequence extends Sequence1 {
  private static final long P = 2147483647;
  private final List<Z> mTerms = new ArrayList<>();
  private long[] mOlder = {1};
  private long[] mPrevious = {1};
  private long[] mOlderInverse = {1};
  private long[] mPreviousInverse = {1};
  private NonzeroHankelSequence mExact;

  private static long inverse(final long x) {
    long v = x;
    long result = 1;
    for (long e = P - 2; e != 0; e >>>= 1, v = v * v % P) {
      if ((e & 1) != 0) {
        result = result * v % P;
      }
    }
    return result;
  }

  private static long[] invertRow(final long[] row) {
    final long[] result = new long[row.length];
    result[0] = 1;
    for (int j = 1; j < row.length; ++j) {
      result[j] = result[j - 1] * row[j] % P;
    }
    long r = inverse(result[result.length - 1]);
    for (int j = result.length - 1; j > 0; --j) {
      result[j] = r * result[j - 1] % P;
      r = r * row[j] % P;
    }
    return result;
  }

  private boolean singular(final int order, final Z candidate) {
    final int last = mTerms.size();
    final int start = last - 2 * (order - 1);
    // A repeated final column is a direct exact certificate, even at very large orders.
    for (int j = 0; j < order - 1; ++j) {
      if (candidate.equals(mTerms.get(start + j + order - 1))) {
        int i = 0;
        while (i < order - 1 && mTerms.get(start + i + j).equals(mTerms.get(start + i + order - 1))) {
          ++i;
        }
        if (i == order - 1) {
          return true;
        }
      }
    }
    final DefaultMatrix<Q> matrix = new DefaultMatrix<>(order, order, Q.ZERO);
    for (int i = 0; i < order; ++i) {
      for (int j = 0; j < order; ++j) {
        final int index = start + i + j;
        matrix.set(i, j, new Q(index == last ? candidate : mTerms.get(index)));
      }
    }
    return new MatrixField<>(order, Rationals.SINGLETON).det(matrix).isZero();
  }

  private Z exactNext(final Z candidate) {
    mExact = new NonzeroHankelSequence(NonzeroHankelSequence.Mode.ANY);
    for (final Z term : mTerms) {
      if (!term.equals(mExact.next())) {
        throw new IllegalStateException("Inconsistent Hankel certificate");
      }
    }
    final Z next = mExact.next();
    if (!candidate.equals(next)) {
      throw new IllegalStateException("Inconsistent Hankel candidate");
    }
    return next;
  }

  @Override
  public Z next() {
    if (mExact != null) {
      return mExact.next();
    }
    final int max = (mTerms.size() + 2) / 2;
    final long[] constants = new long[max + 1];
    for (int k = 2; k <= max; ++k) {
      final long t = mPrevious[k - 1];
      final long numerator = (mOlder[k - 1] * constants[k - 1] - t * t) % P;
      constants[k] = (numerator < 0 ? numerator + P : numerator) * mOlderInverse[k - 2] % P;
    }
    final long[] row = new long[max + 1];
    row[0] = 1;
    for (Z v = Z.ONE; ; v = v.add(1)) {
      final long x = v.mod(P);
      row[1] = x;
      boolean collision = x == 0;
      boolean excluded = false;
      for (int k = 2; k <= max; ++k) {
        row[k] = (mOlder[k - 1] * x + constants[k]) % P;
        if (row[k] == 0) {
          // A modular zero cannot reject a candidate without an exact zero witness.
          if (singular(k, v)) {
            excluded = true;
            break;
          }
          collision = true;
        }
      }
      if (!excluded) {
        if (collision) {
          // An accepted zero modulo P cannot be used as a divisor in later rows.
          return exactNext(v);
        }
        mTerms.add(v);
        mOlder = mPrevious;
        mPrevious = row;
        mOlderInverse = mPreviousInverse;
        mPreviousInverse = invertRow(row);
        return v;
      }
    }
  }
}
