package irvine.oeis.a212;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterNumberSequence;

/**
 * A212128 Nonprimes whose arithmetic derivative equals the sum of its proper divisors.
 * @author Gregory Morse
 */
public class A212128 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A212128() {
    super(1, k -> !Predicates.PRIME.is(k) && Functions.ARD.z(k).equals(Functions.SIGMA1.z(k).subtract(k)));
  }
}
