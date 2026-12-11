package irvine.oeis.a366;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A366280 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A366279(i) = A366279(j) for all i, j &gt;= 0.
 * @author Gregory Morse
 */
public class A366280 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A366280() {
    super(0, new A366279());
  }
}
