package irvine.oeis.a327;

import irvine.math.partition.PrimeIndexDivisors;
import irvine.math.partition.PrimeIndexDivisors.Rule;
import irvine.oeis.PrimeIndexFilter;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A327540 Number of factorizations of A327534(n), the n-th number that is 1, prime, or whose prime indices are relatively prime, into numbers &gt; 1 satisfying the same conditions.
 * @author Gregory Morse
 */
public class A327540 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A327540() {
    super(1, new PrimeIndexFilter(1, p -> p.length() == 0 || Rule.PRIME_OR_RELATIVELY_PRIME.accepts(p)),
      n -> PrimeIndexDivisors.factorizations(n, Rule.PRIME_OR_RELATIVELY_PRIME));
  }
}
