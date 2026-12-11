package irvine.oeis.a335;

import irvine.oeis.DivisorBisection;
import irvine.oeis.DivisorBisection.Kind;
import irvine.oeis.FilterNumberSequence;

/**
 * A335143 Nonunitary Zumkeller numbers (A335142) whose set of nonunitary divisors can be partitioned into two disjoint sets of equal sum in a single way.
 * @author Gregory Morse
 */
public class A335143 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A335143() {
    super(1, n -> DivisorBisection.unique(n, Kind.NONUNITARY));
  }
}
