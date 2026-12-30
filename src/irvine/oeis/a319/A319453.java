package irvine.oeis.a319;

import irvine.math.predicate.Predicates;
import irvine.oeis.triangle.RestrictedPartTriangle;

/**
 * A319453 Number T(n,k) of partitions of n into exactly k nonzero decimal palindromes; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A319453 extends RestrictedPartTriangle {

  /** Construct the sequence. */
  public A319453() {
    super(k -> Predicates.PALINDROME.is(10, k), false, true);
  }
}
