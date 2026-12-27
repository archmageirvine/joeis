package irvine.oeis.a290;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.a096.A096234;

/**
 * A290574 Self numbers that are the product of two self numbers greater than one.
 * @author Gregory Morse
 */
public class A290574 extends FilterSequence {

  /** Construct the sequence. */
  public A290574() {
    super(1, new A000027(), t -> {
      final long n = t.longValueExact();
      if (A096234.generator(n) < 0) {
        for (final Z d : Jaguar.factor(n).divisors()) {
          final long k = d.longValue();
          if (k > 1 && k <= n / k && A096234.generator(k) < 0 && A096234.generator(n / k) < 0) {
            return true;
          }
        }
      }
      return false;
    });
  }
}
