package irvine.oeis.a327;

import irvine.math.partition.PrimeIndexDivisors;
import irvine.math.partition.PrimeIndexDivisors.Rule;
import irvine.oeis.PrimeIndexFilter;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A327518 Number of factorizations of A302696(n), the n-th number that is 1, 2, or a nonprime number with pairwise coprime prime indices, into factors &gt; 1 satisfying the same conditions.
 * @author Gregory Morse
 */
public class A327518 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A327518() {
    super(1, new PrimeIndexFilter(1, p -> p.length() == 0 || Rule.PAIRWISE_OR_TWO.accepts(p)),
      n -> PrimeIndexDivisors.factorizations(n, Rule.PAIRWISE_OR_TWO));
  }
}
