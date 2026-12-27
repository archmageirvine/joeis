package irvine.oeis.a344;

import irvine.math.predicate.Predicates;
import irvine.oeis.triangle.RestrictedPartTriangle;

/**
 * A344447 Number T(n,k) of partitions of n into k semiprimes; triangle T(n,k), n&gt;=0, read by rows.
 * @author Gregory Morse
 */
public class A344447 extends RestrictedPartTriangle {

  /** Construct the sequence. */
  public A344447() {
    super(Predicates.SEMIPRIME::is, false, false);
  }
}
