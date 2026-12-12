package irvine.oeis.a327;

import irvine.math.partition.PrimeIndexDivisors.Rule;
import irvine.oeis.PrimeIndexFilter;

/**
 * A327534 Numbers that are 1, prime, or whose prime indices are relatively prime.
 * @author Gregory Morse
 */
public class A327534 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A327534() {
    super(1, p -> p.length() == 0 || Rule.PRIME_OR_RELATIVELY_PRIME.accepts(p));
  }
}
