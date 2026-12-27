package irvine.oeis.a243;

import irvine.math.predicate.Predicates;
import irvine.oeis.triangle.RestrictedPartTriangle;

/**
 * A243148 Triangle read by rows: T(n,k) = number of partitions of n into k nonzero squares; n &gt;= 0, 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A243148 extends RestrictedPartTriangle {

  /** Construct the sequence. */
  public A243148() {
    super(Predicates.SQUARE::is, false, true);
  }
}
