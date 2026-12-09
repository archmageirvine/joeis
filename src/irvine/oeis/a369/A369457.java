package irvine.oeis.a369;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A369457 Lexicographically  earliest infinite sequence such that a(i) = a(j) =&gt; A369456(i) = A369456(j) for all i, j &gt;= 0.
 * i, j &gt;= 0.
 * @author Gregory Morse
 */
public class A369457 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A369457() {
    super(0, new A369456());
  }
}
