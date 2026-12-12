package irvine.oeis.a327;

import irvine.math.partition.PrimeIndexDivisors;
import irvine.math.partition.PrimeIndexDivisors.Rule;
import irvine.oeis.PrimeIndexFilter;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A327533 Number of factorizations of the n-th number that is 1 or whose prime indices are relatively prime A289509(n - 1) into numbers &gt; 1 satisfying the same conditions.
 * @author Gregory Morse
 */
public class A327533 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A327533() {
    super(1, new PrimeIndexFilter(1, p -> p.length() == 0 || Rule.RELATIVELY_PRIME.accepts(p)),
      n -> PrimeIndexDivisors.factorizations(n, Rule.RELATIVELY_PRIME));
  }
}
