package irvine.oeis.a364;

import irvine.oeis.base.MotzkinLevelVisitTriangle;

/**
 * A364386 Triangle T(n,k) read by rows: the number of Motzkin paths of length n that have k nodes at their peak level, 1 &lt;= k &lt;= n+1.
 * @author Gregory Morse
 */
public class A364386 extends MotzkinLevelVisitTriangle {

  /** Construct the sequence. */
  public A364386() {
    super(false);
  }
}
