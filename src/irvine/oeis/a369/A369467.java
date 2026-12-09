package irvine.oeis.a369;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A369467 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A369465(i) = A369465(j) and A369465(A163511(i)) = A369465(A163511(j)), for all i, j &gt;= 1.
 * A369465(A163511(i)) = A369465(A163511(j)), for all i, j &gt;= 1.
 * @author Gregory Morse
 */
public class A369467 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A369467() {
    super(1, new A369465(), new A369458().skip(1));
  }
}
