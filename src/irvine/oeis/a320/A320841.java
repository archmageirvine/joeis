package irvine.oeis.a320;

import irvine.math.predicate.Predicates;
import irvine.oeis.triangle.RestrictedPartTriangle;

/**
 * A320841 Number T(n,k) of partitions of n into k positive cubes; triangle T(n,k), n &gt;= 0, 0 &lt;= k &lt;= n, read by rows.
 * @author Gregory Morse
 */
public class A320841 extends RestrictedPartTriangle {

  /** Construct the sequence. */
  public A320841() {
    super(Predicates.CUBE::is, false, true);
  }
}
