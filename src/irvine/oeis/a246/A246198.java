package irvine.oeis.a246;

import irvine.oeis.DivisorBisection;
import irvine.oeis.DivisorBisection.Kind;
import irvine.oeis.FilterNumberSequence;

/**
 * A246198 Half-Zumkeller numbers: numbers n whose proper positive divisors can be partitioned into two disjoint sets whose sums are equal.
 * @author Gregory Morse
 */
public class A246198 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A246198() {
    super(1, n -> DivisorBisection.exists(n, Kind.PROPER, false));
  }
}
