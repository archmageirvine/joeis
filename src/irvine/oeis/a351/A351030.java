package irvine.oeis.a351;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A351030 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A351031(i) = A351031(j) and A351032(i) = A351032(j), for all i, j &gt;= 1.
 * @author Gregory Morse
 */
public class A351030 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A351030() {
    super(1, new A351031(), new A351032());
  }
}
