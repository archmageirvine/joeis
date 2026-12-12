package irvine.oeis.a332;

import irvine.oeis.DivisorBisection;
import irvine.oeis.FilterNumberSequence;

/**
 * A332956 Symmetrical Zumkeller numbers: numbers s whose divisors can be partitioned into two disjoint sets with equal sum and whose non-divisors less than s can also be partitioned in such a way.
 * @author Gregory Morse
 */
public class A332956 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A332956() {
    super(1, DivisorBisection::symmetrical);
  }
}
