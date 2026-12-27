package irvine.oeis.a176;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.base.DigitEdits;

/**
 * A176822 Primes p with at least one decimal digit 2 that remain prime after removing all 2's.
 * @author Gregory Morse
 */
public class A176822 extends FilterSequence {

  /** Construct the sequence. */
  public A176822() {
    super(1, new A000040(), p -> {
      final String s = p.toString();
      final String t = s.replace("2", "");
      return t.length() < s.length() && DigitEdits.number(t).isPrime();
    });
  }
}
