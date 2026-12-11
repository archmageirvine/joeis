package irvine.oeis.a366;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A366392 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A366390(i) = A366390(j) for all i, j &gt;= 1, where A366390 is the Dirichlet inverse of A366389.
 * @author Gregory Morse
 */
public class A366392 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A366392() {
    super(1, new A366390());
  }
}
