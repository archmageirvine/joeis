package irvine.oeis.a353;

import irvine.math.predicate.Predicates;
import irvine.oeis.prime.PrimeGapRun;

/**
 * A353135 Primes having Fibonacci prime gaps to both neighbor primes.
 * @author Gregory Morse
 */
public class A353135 extends PrimeGapRun {

  /** Construct the sequence. */
  public A353135() {
    super(1, 2, 1, Predicates.FIBONACCI::is);
  }
}
