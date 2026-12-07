package irvine.oeis.a402;

import irvine.math.cr.CR;

/**
 * A402066 Order array, U, of the array W given by w(n, k) = k*(e+1)^n, for n &gt;= 1, k &gt;= 1, infinite square array array read by descending antidiagonals; see Comments.
 * @author Sean A. Irvine
 */
public class A402066 extends A402065 {

  /** Construct the sequence. */
  public A402066() {
    super(CR.E.add(1));
  }
}
