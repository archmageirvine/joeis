package irvine.oeis.a351;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A351033 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A351031(i) = A351031(j), for all i, j &gt;= 1.
 * @author Gregory Morse
 */
public class A351033 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A351033() {
    super(1, new A351031());
  }
}
