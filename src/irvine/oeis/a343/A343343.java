package irvine.oeis.a343;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A343343 Numbers with either no prime index dividing, or no prime index divisible by all the other prime indices.
 * @author Gregory Morse
 */
public class A343343 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A343343() {
    super(true, p -> {
      for (final int i : p) {
        if (p[0] % i != 0 || i % p[p.length - 1] != 0) {
          return true;
        }
      }
      return false;
    });
  }
}
