package irvine.oeis.a022;

import irvine.oeis.recur.QuotientSumSequence;

/**
 * A022857 a(n) = [ a(n-1)/a(1) + a(n-2)/a(2) + ... + a(1)/a(n-1) ], for n &gt;= 3.
 * @author Sean A. Irvine
 */
public class A022857 extends QuotientSumSequence {

  /** Construct the sequence. */
  public A022857() {
    super(1, 1, Mode.REVERSE, false);
  }
}
