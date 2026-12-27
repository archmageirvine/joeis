package irvine.oeis.a341;

import irvine.math.predicate.Predicates;
import irvine.oeis.triangle.RestrictedPartTriangle;

/**
 * A341040 Number T(n,k) of partitions of n into k distinct nonzero squares; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=A248509(n), read by rows.
 * @author Gregory Morse
 */
public class A341040 extends RestrictedPartTriangle {

  /** Construct the sequence. */
  public A341040() {
    super(Predicates.SQUARE::is, true, false);
  }
}
