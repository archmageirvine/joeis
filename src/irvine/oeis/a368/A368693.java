package irvine.oeis.a368;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A368693 Lexicographically  earliest infinite sequence such that a(i) = a(j) =&gt; A368698(i) = A368698(j) for all i, j &gt;= 0.
 * i, j &gt;= 0.
 * @author Gregory Morse
 */
public class A368693 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A368693() {
    super(0, new A368698());
  }
}
