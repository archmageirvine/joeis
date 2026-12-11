package irvine.oeis.a335;

import irvine.oeis.DivisorBisection;
import irvine.oeis.DivisorBisection.Kind;
import irvine.oeis.FilterNumberSequence;

/**
 * A335199 Infinitary Zumkeller numbers (A335197) whose set of infinitary divisors can be partitioned into two disjoint sets of equal sum in a single way.
 * @author Gregory Morse
 */
public class A335199 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A335199() {
    super(1, n -> DivisorBisection.unique(n, Kind.INFINITARY));
  }
}
