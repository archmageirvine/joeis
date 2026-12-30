package irvine.oeis.a330;

import irvine.oeis.a328.A328478;
import irvine.oeis.transform.OrdinalTransformSequence;

/**
 * A330752 Number of values of k, 1 &lt;= k &lt;= n, with A328478(k) = A328478(n), where A328478(n) gives the remainder when all maximal primorial divisors of n (from the largest to smallest) have been divided out.
 * @author Gregory Morse
 */
public class A330752 extends OrdinalTransformSequence {

  /** Construct the sequence. */
  public A330752() {
    super(1, new A328478());
  }
}
