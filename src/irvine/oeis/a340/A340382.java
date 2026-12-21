package irvine.oeis.a340;

import irvine.oeis.a278.A278222;
import irvine.oeis.a291.A291759;
import irvine.oeis.transform.DirectTransformSequence;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A340382 Lexicographically earliest  infinite sequence such that a(i) = a(j) =&gt; A278222(A291759(i)) = A278222(A291759(j)), for all i, j &gt;= 1.
 * @author Gregory Morse
 */
public class A340382 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A340382() {
    super(1, new DirectTransformSequence(1, new A278222(), new A291759()));
  }
}
