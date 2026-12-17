package irvine.oeis.a323;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A323387 Primes whose digits are distinct square digits, i.e., consisting of only digits 0, 1, 4, 9.
 * @author Georg Fischer, Gregory Morse
 */
public class A323387 extends FiniteSequence {

  protected A323387(final String digits) {
    super(1, FINITE, new Z[0]);
    final long limit = Z.TEN.pow(digits.length()).longValueExact();
    int mask = 0;
    for (int k = 0; k < digits.length(); ++k) {
      mask |= 1 << (digits.charAt(k) - '0');
    }
    for (long p = 2; p < limit; p = Functions.NEXT_PRIME.l(p)) {
      final int bits = Functions.SYNDROME.i(p);
      if ((bits & ~mask) == 0 && Integer.bitCount(bits) == Functions.DIGIT_LENGTH.i(p)) {
        add(Z.valueOf(p));
      }
    }
  }

  /** Construct the sequence. */
  public A323387() {
    this("0149");
  }
}
