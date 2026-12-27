package irvine.oeis.a052;

import irvine.math.group.SymmetricGroup;
import irvine.math.polynomial.HararyMultiply;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A052370 Number of 6 X 6 binary matrices with n=0...36 ones up to row and column permutations.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A052370 extends FiniteSequence {

  private static Polynomial<Q> row(final int m, final int n) {
    return SymmetricGroup.create(m).cycleIndex().op(HararyMultiply.OP, SymmetricGroup.create(n).cycleIndex()).applyOnePlusXToTheN(m * n);
  }

  protected A052370(final int n, final boolean noZeros) {
    super(noZeros ? n : 0, FINITE, new Z[0]);
    final Polynomial<Q> all = row(n, n);
    // Deleting one zero row (or column) is reversible up to permutations.
    final Polynomial<Q> one = noZeros ? row(n, n - 1) : null;
    final Polynomial<Q> both = noZeros ? row(n - 1, n - 1) : null;
    for (int k = getOffset(); k <= n * n; ++k) {
      final Z t = all.coeff(k).toZ();
      add(noZeros ? t.subtract(one.coeff(k).toZ().multiply2()).add(both.coeff(k).toZ()) : t);
    }
  }

  /** Construct the sequence. */
  public A052370() {
    this(6, false);
  }
}
