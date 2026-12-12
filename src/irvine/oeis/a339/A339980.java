package irvine.oeis.a339;

import irvine.oeis.DivisorBisection;
import irvine.oeis.DivisorBisection.Kind;
import irvine.oeis.FilterNumberSequence;

/**
 * A339980 Coreful Zumkeller numbers (A339979) whose set of coreful divisors can be partitioned into two disjoint sets of equal sum in a single way.
 * @author Gregory Morse
 */
public class A339980 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A339980() {
    super(1, n -> DivisorBisection.unique(n, Kind.COREFUL));
  }
}
