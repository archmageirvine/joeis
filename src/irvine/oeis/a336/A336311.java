package irvine.oeis.a336;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A336311 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A278222(A336120(i)) = A278222(A336120(j)) and A278222(A336125(i)) = A278222(A336125(j)) for all i, j &gt;= 1.
 * @author Gregory Morse
 */
public class A336311 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A336311() {
    super(1, new A336312(), new A336313());
  }
}
