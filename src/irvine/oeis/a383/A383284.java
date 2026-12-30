package irvine.oeis.a383;

import irvine.oeis.a265.A265576;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A383284 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A265576(i) = A265576(j), for all i, j &gt;= 1, where A265576 is the LCM-transform of EKG-sequence.
 * @author Gregory Morse
 */
public class A383284 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A383284() {
    super(1, new A265576());
  }
}
