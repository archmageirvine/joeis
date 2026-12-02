package irvine.oeis.a361;

import irvine.oeis.a343.A343029;
import irvine.oeis.a343.A343030;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A361020 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A343029(i) = A343029(j) and A343030(i) = A343030(j) for all i, j &gt;= 0.
 * @author Gregory Morse
 */
public class A361020 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A361020() {
    super(0, new A343029(), new A343030());
  }
}
