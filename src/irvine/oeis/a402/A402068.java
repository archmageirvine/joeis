package irvine.oeis.a402;

import irvine.math.cr.CR;

/**
 * A402068 Order array, U, of the array W given by w(n, k) = k*(2e)^n, for n &gt;= 1, k &gt;= 1, infinite square array read by descending antidiagonals; see Comments.
 * @author Sean A. Irvine
 */
public class A402068 extends A402065 {

  /** Construct the sequence. */
  public A402068() {
    super(CR.E.multiply(2));
  }
}
