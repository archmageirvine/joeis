package irvine.oeis.a351;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A351034 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A351032(i) = A351032(j), for all i, j &gt;= 1.
 * @author Gregory Morse
 */
public class A351034 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A351034() {
    super(1, new A351032());
  }
}
