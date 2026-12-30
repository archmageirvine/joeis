package irvine.oeis.a361;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A361133 a(n) = n for n &lt;= 3. Let h, i, j represent a(n-3), a(n-2), a(n-1) respectively. For n &gt; 3, if there is a symmetric difference in the sets of distinct primes dividing h and j, with greatest member p then a(n) is the least novel multiple of p. Otherwise, a(n) is the least novel k such that (k,i) &gt; 1.
 * @author Gregory Morse
 */
public class A361133 extends LeastUnusedMultipleSequence {

  /** Construct the sequence. */
  public A361133() {
    super(3);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    final Z a = Functions.RAD.z(h);
    final Z b = Functions.RAD.z(j);
    if (!a.equals(b)) {
      return multiple(Functions.GPF.z(a.multiply(b).divide(a.gcd(b).square())));
    }
    Z best = null;
    for (final Z p : Jaguar.factor(i).toZArray()) {
      final Z t = multiple(p);
      best = best == null ? t : best.min(t);
    }
    return best;
  }
}
