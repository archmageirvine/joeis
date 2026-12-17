package irvine.oeis.a022;

import irvine.oeis.recur.QuotientSumSequence;

/**
 * A022870 a(n) = [ a(n-1)/a(1) ] + [ a(n-2)/a(2) ] + ... + [ a(1)/a(n-1) ], for n &gt;= 3.
 * @author Sean A. Irvine
 */
public class A022870 extends QuotientSumSequence {

  /** Construct the sequence. */
  public A022870() {
    super(2, 2, Mode.REVERSE, true);
  }
}
