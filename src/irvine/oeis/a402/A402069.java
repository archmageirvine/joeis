package irvine.oeis.a402;

import irvine.math.cr.CR;

/**
 * A402069 Order array, U, of the array W given by w(n, k) = k*(2 + sqrt(3))^n, for n &gt;= 1, k &gt;= 1, infinite square array array read by descending antidiagonals; see Comments.
 * @author Sean A. Irvine
 */
public class A402069 extends A402065 {

  /** Construct the sequence. */
  public A402069() {
    super(CR.THREE.sqrt().add(2));
  }
}
