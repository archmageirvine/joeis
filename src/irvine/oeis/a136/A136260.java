package irvine.oeis.a136;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A136260 Primes which contain the digit 2 or the digit 3.
 * @author Gregory Morse
 */
public class A136260 extends FilterSequence {

  /** Construct the sequence. */
  public A136260() {
    super(1, new A000040(), p -> {
      final String s = p.toString();
      return s.indexOf('2') >= 0 || s.indexOf('3') >= 0;
    });
  }
}
