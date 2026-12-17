package irvine.oeis.a022;

import irvine.oeis.recur.QuotientSumSequence;

/**
 * A022877 a(n) = floor( a(n-1)/a(1) + a(n-3)/a(3) + a(n-5)/a(5) + ... ), for n &gt;= 3 with a(1) = 1 and a(2) = 3.
 * @author Sean A. Irvine
 */
public class A022877 extends QuotientSumSequence {

  /** Construct the sequence. */
  public A022877() {
    super(1, 3, Mode.ODD, false);
  }
}
