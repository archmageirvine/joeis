package irvine.oeis.a335;

import irvine.oeis.DivisorBisection;
import irvine.oeis.DivisorBisection.Kind;
import irvine.oeis.FilterNumberSequence;

/**
 * A335197 Infinitary Zumkeller numbers: numbers whose set of infinitary divisors can be partitioned into two disjoint sets of equal sum.
 * @author Gregory Morse
 */
public class A335197 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A335197() {
    super(1, n -> DivisorBisection.exists(n, Kind.INFINITARY, false));
  }
}
