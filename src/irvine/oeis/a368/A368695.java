package irvine.oeis.a368;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A368695 Lexicographically  earliest infinite sequence such that a(i) = a(j) =&gt; A368694(i) = A368694(j) for all i, j &gt;= 0.
 * i, j &gt;= 0.
 * @author Gregory Morse
 */
public class A368695 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A368695() {
    super(0, new A368694());
  }
}
