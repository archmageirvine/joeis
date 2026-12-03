package irvine.oeis.a346;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a017.A017377;

/**
 * A346950 Positive integers k that are the product of two integers ending with 3.
 * @author Gregory Morse
 */
public class A346950 extends FilterSequence {

  /** Construct the sequence. */
  public A346950() {
    super(1, new A017377(), n -> countDivisors(n) > 0);
  }

  static long countDivisors(final Z n) {
    long count = 0;
    for (final Z d : Jaguar.factor(n).divisors()) {
      if (d.mod(10) == 3) {
        ++count;
      }
    }
    return count;
  }
}
