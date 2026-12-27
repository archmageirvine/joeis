package irvine.oeis.a244;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.base.DigitEdits;

/**
 * A244555 Primes which remain prime when the last digit is replaced by its square.
 * @author Gregory Morse
 */
public class A244555 extends FilterSequence {

  /** Construct the sequence. */
  public A244555() {
    super(1, new A000040(), p -> {
      final String s = p.toString();
      final int d = s.charAt(s.length() - 1) - '0';
      return DigitEdits.number(s.substring(0, s.length() - 1) + d * d).isPrime();
    });
  }
}
