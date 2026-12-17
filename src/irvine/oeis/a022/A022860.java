package irvine.oeis.a022;

import irvine.oeis.recur.QuotientSumSequence;

/**
 * A022860 a(n) = [ a(n-1)/a(1) ] + [ a(n-3)/a(3) ] + [ a(n-5)/a(5) ] + ..., for n &gt;= 3.
 * @author Sean A. Irvine
 */
public class A022860 extends QuotientSumSequence {

  /** Construct the sequence. */
  public A022860() {
    super(1, 1, Mode.ODD, true);
  }
}
