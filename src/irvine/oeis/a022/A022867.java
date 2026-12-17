package irvine.oeis.a022;

import irvine.oeis.recur.QuotientSumSequence;

/**
 * A022867 a(n) = [ a(n-1)/a(1) + a(n-1)/a(2) + ... + a(n-1)/a(n-1) ] for n &gt;= 3, with initial terms 2,2.
 * @author Sean A. Irvine
 */
public class A022867 extends QuotientSumSequence {

  /** Construct the sequence. */
  public A022867() {
    super(2, 2, Mode.PREVIOUS, false);
  }
}
