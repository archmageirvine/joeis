package irvine.oeis.transform;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.IntFunction;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.DirectSequence;

/**
 * Arrangements of distinct elements selected from a graded set.
 * @author Gregory Morse
 */
public abstract class DistinctElementTransform extends AbstractSequence implements DirectSequence {

  /** Symmetries of the arrangement. */
  protected enum Order { LINEAR, REVERSIBLE, CYCLIC, BRACELET, UNORDERED }

  /** Whether distinct objects of the same size may be selected together. */
  protected enum Distinct { ELEMENTS, SIZES }

  private final Distinct mDistinct;

  private final Order mOrder;
  private final boolean mLabeled;
  private final int mShift;
  private final IntFunction<Z> mInput;
  private final List<Z[]> mRows = new ArrayList<>();
  private final List<Z> mTerms = new ArrayList<>();
  private int mN;

  /**
   * Construct the transform. For a self-transform, the input of size k is
   * the output of size k - shift, with initial ones for a positive shift.
   * For zero shift, start with two elements of size one and omit singletons.
   * @param offset first sequence index
   * @param order symmetries
   * @param labeled use exponential weights
   * @param shift number of initial ones
   * @param input number of elements of each size, or null for a self-transform
   */
  protected DistinctElementTransform(final int offset, final Order order, final boolean labeled, final int shift, final IntFunction<Z> input) {
    this(offset, order, labeled, Distinct.ELEMENTS, shift, input);
  }

  /**
   * Construct the transform with a specified distinctness rule.
   * @param offset first sequence index
   * @param order symmetries
   * @param labeled use exponential weights
   * @param distinct distinctness rule
   * @param shift number of initial terms
   * @param input multiplicities, or null for a self-transform
   */
  protected DistinctElementTransform(final int offset, final Order order, final boolean labeled, final Distinct distinct, final int shift, final IntFunction<Z> input) {
    super(offset);
    mDistinct = distinct;
    mN = offset - 1;
    mOrder = order;
    mLabeled = labeled;
    mShift = shift;
    mInput = input;
    mRows.add(new Z[] {Z.ONE});
    mTerms.add(Z.ONE);
  }

  /** Initial term of a shifted self-transform. */
  protected Z initial() {
    return Z.ONE;
  }

  private Z arrangements(final int m, final Z cyclic) {
    switch (mOrder) {
      case CYCLIC:
        return cyclic;
      case BRACELET:
        return m == 2 ? Z.ONE : cyclic.divide2();
      case UNORDERED:
        return Z.ONE;
      case REVERSIBLE:
        return cyclic.multiply(m).divide2();
      default:
        return cyclic.multiply(m);
    }
  }

  // In the unordered case set y = 1 and use x F' = F (x F'/F).
  // Store the coefficients of F and x F'/F, and the input, in that order.
  private void unordered(final int n, final boolean reduced) {
    Z log = Z.ZERO;
    Z sum = Z.ZERO;
    for (int k = 1; k < n; ++k) {
      final Z[] lower = mRows.get(k);
      final Z choose = mLabeled ? Binomial.binomial(n, k) : Z.ONE;
      sum = sum.add(lower[1].multiply(mRows.get(n - k)[0]).multiply(choose));
      if (n % k == 0) {
        Z weight = lower[2].multiply(k);
        if (mLabeled) {
          for (int j = n; j > k; j -= k) {
            weight = weight.multiply(Binomial.binomial(j, k));
          }
        }
        log = log.signedAdd(((n / k) & 1) != 0, weight);
      }
    }
    final Z multiple = sum.add(log).divide(n);
    final Z input = reduced ? (n == 1 ? Z.TWO : multiple) : (mInput == null ? mTerms.get(n) : mInput.apply(n));
    final Z total = multiple.add(input);
    mRows.add(new Z[] {total, log.add(input.multiply(n)), input});
    mTerms.add(reduced ? input : total);
  }

  private void advance() {
    final int n = mRows.size();
    final boolean reduced = mInput == null && mShift == 0;
    if (mOrder == Order.UNORDERED && mDistinct == Distinct.ELEMENTS) {
      unordered(n, reduced);
      return;
    }
    final int degree = mDistinct == Distinct.SIZES ? Functions.TRINV.i(n) : n;
    final Z[] row = new Z[degree + 1];
    Arrays.fill(row, Z.ZERO);
    // F = product_k (1 + y x^k / k!)^b(k), omitting k! for ordinary weights.
    // Use y F' = F sum_{k,i>=1} (-1)^(i-1) b(k) (y x^k / k!)^i.
    // For distinct sizes, each factor is 1 + b(k) y x^k / k!, so use b(k)^i.
    // Rows store n! [x^n] F for labeled objects, [x^n] F otherwise.
    for (int k = 1; k < n; ++k) {
      Z weight = mRows.get(k)[1];
      if (!weight.isZero()) {
        for (int i = 1, r = n - k; r >= 0 && i <= degree; ++i, r -= k) {
          if (mDistinct == Distinct.SIZES && i > 1) {
            weight = weight.multiply(mRows.get(k)[1]);
          }
          if (mLabeled) {
            weight = weight.multiply(Binomial.binomial(r + k, k));
          }
          final Z[] lower = mRows.get(r);
          for (int j = 0; j < lower.length && i + j <= degree; ++j) {
            if (!lower[j].isZero()) {
              row[i + j] = row[i + j].signedAdd((i & 1) != 0, lower[j].multiply(weight));
            }
          }
        }
      }
    }
    if (!reduced) {
      row[1] = mInput == null ? mTerms.get(n) : mInput.apply(n);
    }
    Z sum = row[1];
    Z factorial = Z.ONE;
    int length = 2;
    for (int m = 2; m <= degree; ++m) {
      final Z cyclic = factorial;
      factorial = factorial.multiply(m);
      if (!row[m].isZero()) {
        row[m] = row[m].divide(m);
        sum = sum.add(row[m].multiply(arrangements(m, cyclic)));
        length = m + 1;
      }
    }
    if (reduced) {
      sum = n == 1 ? Z.TWO : sum;
      row[1] = sum;
    }
    mRows.add(Arrays.copyOf(row, length));
    mTerms.add(sum);
  }

  @Override
  public Z a(final long n) {
    final int index = Math.toIntExact(n);
    while (mTerms.size() <= mShift) {
      mTerms.add(initial());
    }
    while (mTerms.size() <= index) {
      advance();
    }
    return mTerms.get(index);
  }

  @Override
  public Z a(final Z n) {
    return a(n.intValueExact());
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
