package irvine.oeis.a022;

import irvine.oeis.recur.QuotientSumSequence;

/**
 * A022865 a(n) = [ a(n-1)/a(1) + a(n-3)/a(3) + a(n-5)/a(5) + ... ], for n &gt;= 3.
 * @author Sean A. Irvine
 */
public class A022865 extends QuotientSumSequence {

  /** Construct the sequence. */
  public A022865() {
    super(1, 2, Mode.ODD, false);
  }
}
