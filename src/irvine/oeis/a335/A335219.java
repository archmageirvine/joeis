package irvine.oeis.a335;

import irvine.oeis.DivisorBisection;
import irvine.oeis.DivisorBisection.Kind;
import irvine.oeis.FilterNumberSequence;

/**
 * A335219 Exponential Zumkeller numbers (A335218) whose set of exponential divisors can be partitioned into two disjoint sets of equal sum in a single way.
 * @author Gregory Morse
 */
public class A335219 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A335219() {
    super(1, n -> DivisorBisection.unique(n, Kind.EXPONENTIAL));
  }
}
