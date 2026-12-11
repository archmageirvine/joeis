package irvine.oeis.a116;

import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A116424 Triangle read by rows: T(n,k) = the number of Dyck paths of semilength n with k UDUU's, 0 &lt;= k &lt;= floor((n-1)/2).
 * @author Gregory Morse
 */
public class A116424 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A116424() {
    super("UDUU", 1, 2);
  }
}
