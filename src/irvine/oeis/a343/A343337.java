package irvine.oeis.a343;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A343337 Numbers with no prime index divisible by all the other prime indices.
 * @author Gregory Morse
 */
public class A343337 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A343337() {
    super(true, p -> {
      for (final int i : p) {
        if (p[0] % i != 0) {
          return true;
        }
      }
      return false;
    });
  }
}
