package irvine.oeis.a402;

import irvine.math.cr.CR;

/**
 * A402076 Order array, U, of the array W given by w(n, k) = k*(1 + sqrt(5)/2)^n, for n &gt;= 1, k &gt;= 1, infinite square array read by descending antidiagonals; see Comments.
 * @author Sean A. Irvine
 */
public class A402076 extends A402065 {

  /** Construct the sequence. */
  public A402076() {
    super(CR.FIVE.sqrt().divide(2).add(1));
  }
}
