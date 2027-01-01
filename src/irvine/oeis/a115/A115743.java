package irvine.oeis.a115;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a002.A002113;

/**
 * A115743 Squares that are the product of 2 palindromes greater than 1.
 * @author Gregory Morse
 */
public class A115743 extends Sequence1 {

  private final TreeSet<Z> mPending = new TreeSet<>();
  private long mLimit = 1;

  private void extend() {
    final long lo = mLimit;
    mLimit = Math.addExact(lo, 1 + lo / 4);
    final A002113 palindromes = new A002113();
    palindromes.next();
    palindromes.next();
    for (long a = palindromes.next().longValueExact(); a <= mLimit; a = palindromes.next().longValueExact()) {
      // Write a = c*u^2 with c squarefree. The larger factor must be c*v^2.
      final long c = Functions.CORE.l(a);
      final long u = Functions.SQRT.l(a / c);
      final long step = c * u;
      for (long v = Math.max(u, lo / step + 1); v <= mLimit / step; ++v) {
        final long cv = c * v;
        if (cv <= Long.MAX_VALUE / v ? Predicates.PALINDROME.is(cv * v) : Predicates.PALINDROME.is(Z.valueOf(cv).multiply(v))) {
          mPending.add(Z.valueOf(step * v).square());
        }
      }
    }
  }

  @Override
  public Z next() {
    while (mPending.isEmpty()) {
      extend();
    }
    return mPending.pollFirst();
  }
}
