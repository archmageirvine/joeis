package irvine.oeis.a302;

import irvine.oeis.a278.A278524;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A302046 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A046523(A250246(i)) = A046523(A250246(j)), for all i, j &gt;= 1, where A046523(n) is the smallest number with same prime signature as n, and A250246 maps the quasi-factorization based on the sieve of Eratosthenes to the ordinary one.
 * @author Gregory Morse
 */
public class A302046 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A302046() {
    super(1, new A278524());
  }
}
