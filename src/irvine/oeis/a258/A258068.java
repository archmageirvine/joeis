package irvine.oeis.a258;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A258068 Nonnegative integers that can be computed using exactly seven 7's and the four basic arithmetic operations {+, -, *, /}.
 * @author Gregory Morse
 */
public class A258068 extends AbstractSequence {

  /** Construct the sequence. */
  public A258068() {
    this(7);
  }

  private final int mOperands;
  private Iterator<Z> mValues;

  /**
   * Construct the ordered set of nonnegative integers expressible using copies of an integer.
   * @param operands the common operand and number of copies
   */
  protected A258068(final int operands) {
    super(1);
    mOperands = operands;
  }

  private static Iterator<Z> expressions(final int n) {
    final List<Set<Q>> values = new ArrayList<>();
    values.add(Set.of(new Q(n)));
    for (int k = 2; k <= n; ++k) {
      final Set<Q> union = new HashSet<>();
      // Split the expression at its outermost operation. Both operand
      // orders are needed only for subtraction and division.
      for (int j = 1; j <= k / 2; ++j) {
        for (final Q u : values.get(j - 1)) {
          for (final Q v : values.get(k - j - 1)) {
            union.add(u.add(v));
            union.add(u.multiply(v));
            union.add(u.subtract(v));
            union.add(v.subtract(u));
            if (!v.isZero()) {
              union.add(u.divide(v));
            }
            if (!u.isZero()) {
              union.add(v.divide(u));
            }
          }
        }
      }
      values.add(union);
    }
    final Set<Z> integers = new TreeSet<>();
    for (final Q q : values.get(n - 1)) {
      if (q.signum() >= 0 && q.den().isOne()) {
        integers.add(q.num());
      }
    }
    return integers.iterator();
  }

  @Override
  public Z next() {
    if (mValues == null) {
      mValues = expressions(mOperands);
    }
    return mValues.hasNext() ? mValues.next() : null;
  }
}
