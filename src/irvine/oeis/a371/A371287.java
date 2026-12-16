package irvine.oeis.a371;

import irvine.math.function.Functions;
import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A371287 Numbers whose product of prime indices has exactly two distinct prime factors.
 * @author Gregory Morse
 */
public class A371287 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A371287() {
    super(false, p -> Functions.OMEGA.i(product(p)) == 2);
  }
}
