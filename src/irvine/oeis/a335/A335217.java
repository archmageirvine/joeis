package irvine.oeis.a335;

import irvine.oeis.DivisorBisection;
import irvine.oeis.DivisorBisection.Kind;
import irvine.oeis.FilterNumberSequence;

/**
 * A335217 Bi-unitary Zumkeller numbers (A335215) whose set of bi-unitary divisors can be partitioned into two disjoint sets of equal sum in a single way.
 * @author Gregory Morse
 */
public class A335217 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A335217() {
    super(1, n -> DivisorBisection.unique(n, Kind.BIUNITARY));
  }
}
