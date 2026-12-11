package irvine.oeis.a335;

import irvine.oeis.DivisorBisection;
import irvine.oeis.DivisorBisection.Kind;
import irvine.oeis.FilterNumberSequence;

/**
 * A335142 Nonunitary Zumkeller numbers: numbers whose set of nonunitary divisors is nonempty and can be partitioned into two disjoint sets of equal sum.
 * @author Gregory Morse
 */
public class A335142 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A335142() {
    super(1, n -> DivisorBisection.exists(n, Kind.NONUNITARY, false));
  }
}
