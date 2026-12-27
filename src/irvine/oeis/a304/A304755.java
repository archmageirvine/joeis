package irvine.oeis.a304;

import java.util.HashMap;
import java.util.Map;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.a303.A303751;

/**
 * A304755 Suspected divisor-or-multiple permutation: a(1) = 1, and for n &gt; 1, a(n) is either the second smallest divisor of a(n-1) not already present in sequence, or the smallest divisor if it is the only one not yet used, or (if all divisors have been already encountered), a(n) = a(n-1) * {the least power of the least prime not dividing a(n-1) such that the term is not already present}.
 * @author Gregory Morse
 */
public class A304755 extends A303751 {

  private Z second(final Z n, final Z first, final Map<Z, Z> memo) {
    final Z d = least(n);
    if (!d.equals(first)) {
      return d;
    }
    if (memo.containsKey(n)) {
      return memo.get(n);
    }
    Z best = used(n) || first.equals(n) ? Z.ZERO : n;
    for (final Z p : Jaguar.factor(n).toZArray()) {
      final Z t = second(n.divide(p), first, memo);
      if (!t.isZero() && (best.isZero() || t.compareTo(best) < 0)) {
        best = t;
      }
    }
    memo.put(n, best);
    return best;
  }

  @Override
  protected Z select(final Z n) {
    final Z d = least(n);
    if (d.isZero()) {
      return super.select(n);
    }
    final Z t = second(n, d, new HashMap<>());
    return t.isZero() ? d : t;
  }
}
