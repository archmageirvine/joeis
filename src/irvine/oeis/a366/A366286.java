package irvine.oeis.a366;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A366286 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A366285(i) = A366285(j) for all i, j &gt;= 0, where A366285(n) is the denominator of n / A366275(n).
 * @author Gregory Morse
 */
public class A366286 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A366286() {
    super(0, new A366285());
  }
}
