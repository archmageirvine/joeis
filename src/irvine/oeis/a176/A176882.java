package irvine.oeis.a176;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.base.DigitEdits;

/**
 * A176882 Primes p with at least one decimal digit 1 that remain prime after omitting all 1's from p.
 * @author Gregory Morse
 */
public class A176882 extends FilterSequence {

  /** Construct the sequence. */
  public A176882() {
    super(1, new A000040(), p -> {
      final String s = p.toString();
      final String t = s.replace("1", "");
      return t.length() < s.length() && DigitEdits.number(t).isPrime();
    });
  }
}
