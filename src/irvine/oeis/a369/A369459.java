package irvine.oeis.a369;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A369459 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A369458(i) = A369458(j) for all i, j &gt;= 0.
 * i, j &gt;= 0.
 * @author Gregory Morse
 */
public class A369459 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A369459() {
    super(0, new A369458());
  }
}
