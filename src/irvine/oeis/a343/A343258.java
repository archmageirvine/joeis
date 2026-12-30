package irvine.oeis.a343;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterNumberSequence;

/**
 * A343258 Numbers whose binary representation has a prime number of zeros and a prime number of ones.
 * @author Gregory Morse
 */
public class A343258 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A343258() {
    super(1, 0, k -> {
      final int ones = Long.bitCount(k);
      return Predicates.PRIME.is(ones) && Predicates.PRIME.is(Long.SIZE - Long.numberOfLeadingZeros(k) - ones);
    });
  }
}
