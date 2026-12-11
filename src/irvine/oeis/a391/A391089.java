package irvine.oeis.a391;

import irvine.oeis.DivisorBisection;
import irvine.oeis.DivisorBisection.Kind;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001694;

/**
 * A391089 Primitive exponential unitary Zumkeller numbers: powerful numbers whose exponential unitary divisors can be partitioned into two disjoint subsets of equal sum.
 * @author Gregory Morse
 */
public class A391089 extends FilterSequence {

  /** Construct the sequence. */
  public A391089() {
    super(new A001694(), n -> DivisorBisection.exists(n.longValueExact(), Kind.EXPONENTIAL_UNITARY, false));
  }
}
