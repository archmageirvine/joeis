package irvine.oeis.a161;

import irvine.math.predicate.Predicates;
import irvine.oeis.prime.PrimeGapRun;

/**
 * A161534 The smallest of four consecutive primes where all three gaps are perfect squares.
 * @author Gregory Morse
 */
public class A161534 extends PrimeGapRun {

  /** Construct the sequence. */
  public A161534() {
    super(1, 3, 3, Predicates.SQUARE::is);
  }
}
