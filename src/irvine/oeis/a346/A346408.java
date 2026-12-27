package irvine.oeis.a346;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A346408 Primes whose bitwise XOR of decimal digits is a prime.
 * @author Gregory Morse
 */
public class A346408 extends FilterSequence {

  /** Construct the sequence. */
  public A346408() {
    super(1, new A000040(), p -> {
      int xor = 0;
      for (final char c : p.toString().toCharArray()) {
        xor ^= c - '0';
      }
      return Predicates.PRIME.is(xor);
    });
  }
}
