package irvine.oeis.a402;

import irvine.math.cr.CR;

/**
 * A402073 Order array, U, of the array W given by w(n, k) = k*(Pi/2)^n, for n &gt;= 1, k &gt;= 1, infinite square array read by descending antidiagonals; see Comments.
 * @author Sean A. Irvine
 */
public class A402073 extends A402065 {

  /** Construct the sequence. */
  public A402073() {
    super(CR.PI.divide(2));
  }
}
