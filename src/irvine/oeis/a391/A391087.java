package irvine.oeis.a391;

import irvine.oeis.DivisorBisection;
import irvine.oeis.DivisorBisection.Kind;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001694;

/**
 * A391087 Primitive exponential Zumkeller numbers: powerful numbers whose exponential divisors can be partitioned into two disjoint subsets of equal sum.
 * @author Gregory Morse
 */
public class A391087 extends FilterSequence {

  /** Construct the sequence. */
  public A391087() {
    super(new A001694(), n -> DivisorBisection.exists(n.longValueExact(), Kind.EXPONENTIAL, false));
  }
}
