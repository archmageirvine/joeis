package irvine.oeis.a378;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a003.A003961;

/**
 * A378664 Greatest divisor d of n such that sigma(d) &lt;= 2*d &lt; A003961(d), or 1 if no such divisor exists, where A003961 is fully multiplicative with a(p) = nextprime(p).
 * @author Gregory Morse
 */
public class A378664 extends LambdaSequence {

  /**
   * Construct the divisor search.
   * @param strict require a deficient divisor
   */
  protected A378664(final boolean strict) {
    super(1, n -> {
      final A003961 shift = new A003961();
      Z best = Z.ONE;
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (d.compareTo(best) > 0 && Functions.SIGMA1.z(d).compareTo(d.multiply2()) < (strict ? 0 : 1)
          && shift.a(d).compareTo(d.multiply2()) > 0) {
          best = d;
        }
      }
      return best;
    });
  }

  /** Construct the sequence. */
  public A378664() {
    this(false);
  }
}
