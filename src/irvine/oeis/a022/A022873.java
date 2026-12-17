package irvine.oeis.a022;

import irvine.oeis.recur.QuotientSumSequence;

/**
 * A022873 a(n) = [ a(n-1)/a(1) + a(n-1)/a(2) + ... + a(n-1)/a(n-1) ] for n &gt;= 3, with initial terms 2,1.
 * @author Sean A. Irvine
 */
public class A022873 extends QuotientSumSequence {

  /** Construct the sequence. */
  public A022873() {
    super(2, 1, Mode.PREVIOUS, false);
  }
}
