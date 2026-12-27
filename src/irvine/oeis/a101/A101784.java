package irvine.oeis.a101;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.base.DigitEdits;

/**
 * A101784 Primes which remain prime after omitting maximal digit.
 * @author Gregory Morse
 */
public class A101784 extends FilterSequence {

  /** Construct the sequence. */
  public A101784() {
    super(1, new A000040(), p -> {
      final String s = p.toString();
      final int k = s.indexOf((char) ('0' + Functions.DIGIT_MAX.i(10, p)));
      return DigitEdits.number(s.substring(0, k) + s.substring(k + 1)).isPrime();
    });
  }
}
