package irvine.oeis.a402;

import irvine.math.cr.CR;

/**
 * A402071 Order array, U, of the array W given by w(n, k) = k*(3 - sqrt(2))^n, for n &gt;= 1, k &gt;= 1, infinite square array read by descending antidiagonals; see Comments.
 * @author Sean A. Irvine
 */
public class A402071 extends A402065 {

  /** Construct the sequence. */
  public A402071() {
    super(CR.THREE.subtract(CR.SQRT2));
  }
}
