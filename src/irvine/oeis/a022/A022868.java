package irvine.oeis.a022;

import irvine.oeis.recur.QuotientSumSequence;

/**
 * A022868 a(n) = [ a(n-1)/a(1) ] + [ a(n-1)/a(2) ] + ... + [ a(n-1)/a(n-1) ] for n &gt;= 3, with initial terms 2,2.
 * @author Sean A. Irvine
 */
public class A022868 extends QuotientSumSequence {

  /** Construct the sequence. */
  public A022868() {
    super(2, 2, Mode.PREVIOUS, true);
  }
}
