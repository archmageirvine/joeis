package irvine.oeis.transform;

import java.util.ArrayList;
import java.util.List;

import irvine.math.api.Field;
import irvine.math.group.IntegerField;
import irvine.math.z.Z;

/**
 * Provides some support for computing Euler transforms over non-integer fields, or
 * in situations where the <code>EulerTransform</code> class cannot be used.
 * @author Sean A. Irvine
 */
public final class EulerTransformUtils {

  private EulerTransformUtils() { }

  /**
   * Accumulate the Euler transform as its input becomes available.
   * @param <T> coefficient type
   */
  public static final class Accumulator<T> {
    private final Field<T> mField;
    private final List<T> mWeighted = new ArrayList<>();
    private final List<T> mSums = new ArrayList<>();
    private final List<T> mTerms = new ArrayList<>();

    /**
     * Construct the transform with constant term one.
     * @param field coefficient field
     */
    public Accumulator(final Field<T> field) {
      mField = field;
      mWeighted.add(field.zero());
      mSums.add(field.zero());
      mTerms.add(field.one());
    }

    /**
     * Append a(n), starting at n = 1, and return the transformed term b(n).
     * @param value next input
     * @return next output
     */
    public T append(final T value) {
      final int n = mTerms.size();
      final T index = mField.coerce(n);
      mWeighted.add(mField.multiply(index, value));
      // Logarithmic derivative: n*b(n) = sum_{j=1..n} b(n-j) sum_{d|j} d*a(d).
      T sum = mField.zero();
      for (int d = 1; d <= n / d; ++d) {
        if (n % d == 0) {
          sum = mField.add(sum, mWeighted.get(d));
          if (d != n / d) {
            sum = mField.add(sum, mWeighted.get(n / d));
          }
        }
      }
      mSums.add(sum);
      for (int k = 1; k < n; ++k) {
        sum = mField.add(sum, mField.multiply(mTerms.get(n - k), mSums.get(k)));
      }
      final T term = mField.divide(sum, index);
      mTerms.add(term);
      return term;
    }
  }

  /**
   * The next term in an Euler transform.
   * @param fld underlying field
   * @param seq current sequence terms
   * @param n term number
   * @param <T> type of field
   * @return next term of Euler transform
   */
  public static <T> T eulerTransform(final Field<T> fld, final List<T> seq, final int n) {
    final Accumulator<T> transform = new Accumulator<>(fld);
    T term = fld.one();
    for (int k = 0; k < n; ++k) {
      term = transform.append(k < seq.size() ? seq.get(k) : fld.zero());
    }
    return term;
  }

  /**
   * The next term in an Euler transform.
   * @param seq current sequence terms
   * @param n term number
   * @return next term of Euler transform
   */
  public static Z eulerTransform(final List<Z> seq, final int n) {
    return eulerTransform(IntegerField.SINGLETON, seq, n);
  }
}
