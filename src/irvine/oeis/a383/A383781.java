package irvine.oeis.a383;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.base.DigitEdits;

/**
 * A383781 Primes where successively deleting the most significant digit yields a sequence that alternates between a prime and a nonprime at every step until a single-digit number remains.
 * @author Gregory Morse
 */
public class A383781 extends FilterSequence {

  /** Construct the sequence. */
  public A383781() {
    super(1, new A000040(), p -> {
      String s = p.toString();
      boolean prime = true;
      while (s.length() > 1) {
        s = s.substring(1);
        final Z next = DigitEdits.number(s);
        if (next.isPrime() == prime) {
          return false;
        }
        prime = !prime;
      }
      return true;
    });
  }
}
