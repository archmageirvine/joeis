package irvine.oeis.a403;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A403743 Nonsquarefree numbers k admitting a partition into distinct squarefree divisors such that k &lt;= A061350(k).
 * @author Sean A. Irvine
 */
public class A403743 extends FilterNumberSequence {

  // After Miles Englezou

  /** Construct the sequence. */
  public A403743() {
    super(1, 12, 2, n -> {
      if (Predicates.SQUARE_FREE.is(n)) {
        return false;
      }

      final Z rad = Functions.RAD.z(n);
      final FactorSequence fs = Jaguar.factor(n);
      Z t = Z.ONE;
      for (final Z p : fs.toZArray()) {
        final int e = fs.getExponent(p);
        final Z pe = p.pow(e);
        for (int j = 0; j < e; ++j) {
          t = t.multiply(pe.subtract(p.pow(j)));
        }
      }
      if (t.compareTo(n) < 0) {
        return false;
      }
      final Z[] divisors = Jaguar.factor(rad).divisorsSorted();
      final Z s = Functions.SIGMA1.z(rad).subtract(n);
      if (s.signum() < 0) {
        return false;
      }
      // Bitset of achievable subset sums.
      Z b = Z.ONE;
      for (final Z d : divisors) {
        if (d.compareTo(s) > 0) {
          break;
        }
        b = b.or(b.shiftLeft(d.intValueExact()));
        if (b.testBit(s.intValueExact())) {
          return true;
        }
      }
      return b.testBit(s.intValueExact());
    });
  }
}
