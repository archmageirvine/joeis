package irvine.oeis.a360;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A360669 Nonprime numbers &gt; 1 for which the prime indices have the same mean as their first differences.
 * @author Gregory Morse
 */
public class A360669 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A360669() {
    super(false, p -> p.length > 1 && sum(p) * (p.length - 1) == (long) (p[0] - p[p.length - 1]) * p.length);
  }
}
