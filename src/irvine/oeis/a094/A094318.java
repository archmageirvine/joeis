package irvine.oeis.a094;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A094318 Primes n with property that sum of digits that are 1 or a prime is prime.
 * @author Gregory Morse
 */
public class A094318 extends FilterSequence {

  /** Construct the sequence. */
  public A094318() {
    super(1, new A000040(), n -> {
      long sum = 0;
      for (final char c : n.toString().toCharArray()) {
        if (c == '1' || c == '2' || c == '3' || c == '5' || c == '7') {
          sum += c - '0';
        }
      }
      return Predicates.PRIME.is(sum);
    });
  }
}
