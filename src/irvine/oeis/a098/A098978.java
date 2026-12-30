package irvine.oeis.a098;

import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A098978 Triangle read by rows: T(n,k) is number of Dyck n-paths with k UUDDs, 0 &lt;= k &lt;= n/2.
 * @author Gregory Morse
 */
public class A098978 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A098978() {
    super("UUDD", 0, 2);
  }
}
