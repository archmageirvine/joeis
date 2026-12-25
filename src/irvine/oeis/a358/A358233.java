package irvine.oeis.a358;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.PrimorialDigits;

/**
 * A358233 Number of ways n can be expressed as an unordered product of two natural numbers that do not generate any carries when added together in the primorial base.
 * @author Gregory Morse
 */
public class A358233 extends LambdaSequence {

  /** Construct the sequence. */
  public A358233() {
    super(1, n -> factorizations(1L * n));
  }

  private static Z factorizations(final long n) {
    long count = 0;
    final Z z = Z.valueOf(n);
    for (final Z d : Jaguar.factor(n).divisors()) {
      final Z q = z.divide(d);
      if (d.compareTo(q) <= 0 && PrimorialDigits.carryFree(d, q)) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }
}
