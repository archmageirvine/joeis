package irvine.oeis.a366;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A366259 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A366258(i) = A366258(j) for all i, j &gt;= 1, where A366258 is Dirichlet inverse of gcd(n, A366275(n)).
 * @author Gregory Morse
 */
public class A366259 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A366259() {
    super(1, new A366258());
  }
}
