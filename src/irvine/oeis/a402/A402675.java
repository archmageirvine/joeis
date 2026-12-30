package irvine.oeis.a402;

import irvine.factor.util.PowerfulNumberUtils;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001597;

/**
 * A402675 Perfect powers of the form m^k where m is a cubefree number and k &gt;= 2.
 * @author Gregory Morse
 */
public class A402675 extends FilterSequence {

  /** Construct the sequence. */
  public A402675() {
    super(1, new A001597(), k -> PowerfulNumberUtils.allExponents(A402672.base(k), e -> e <= 2));
  }
}
