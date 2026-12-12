package irvine.oeis.a327;

import irvine.math.partition.PrimeIndexDivisors;
import irvine.math.partition.PrimeIndexDivisors.Rule;
import irvine.oeis.PrimeIndexFilter;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A327659 Number of factorizations of A318978(n - 1), the n-th number that is 1 or whose prime indices have a common divisor &gt; 1, into numbers &gt; 1 satisfying the same conditions.
 * @author Gregory Morse
 */
public class A327659 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A327659() {
    super(1, new PrimeIndexFilter(1, p -> p.length() == 0 || Rule.COMMON_DIVISOR.accepts(p)),
      n -> PrimeIndexDivisors.factorizations(n, Rule.COMMON_DIVISOR));
  }
}
