package irvine.oeis.a366;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A366878 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A366875(i) = A366875(j) for all i, j &gt;= 0.
 * i, j &gt;= 0.
 * @author Gregory Morse
 */
public class A366878 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A366878() {
    super(0, new A366875());
  }
}
