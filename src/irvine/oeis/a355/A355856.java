package irvine.oeis.a355;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.base.DigitEdits;

/**
 * A355856 Primes, with at least one prime digit, that remain primes when all of their prime digits are removed.
 * @author Gregory Morse
 */
public class A355856 extends FilterSequence {

  /** Construct the sequence. */
  public A355856() {
    super(1, new A000040(), p -> {
      final String s = p.toString();
      final String t = s.replaceAll("[2357]", "");
      return t.length() < s.length() && DigitEdits.number(t).isPrime();
    });
  }
}
