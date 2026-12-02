package irvine.oeis.a351;

import irvine.oeis.a344.A344025;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A351236 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A344025(i) = A344025(j) and A351085(i) = A351085(j) for all i, j &gt;= 1.
 * @author Gregory Morse
 */
public class A351236 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A351236() {
    super(1, new A344025(), new A351085().skip(1));
  }
}
