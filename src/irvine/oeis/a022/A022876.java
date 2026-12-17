package irvine.oeis.a022;

import irvine.oeis.recur.QuotientSumSequence;

/**
 * A022876 a(n) = [ a(n-1)/a(1) ] + [ a(n-2)/a(2) ] + ... + [ a(1)/a(n-1) ], for n &gt;= 3.
 * @author Sean A. Irvine
 */
public class A022876 extends QuotientSumSequence {

  /** Construct the sequence. */
  public A022876() {
    super(2, 1, Mode.REVERSE, true);
  }
}
