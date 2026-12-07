package irvine.oeis.a340;

import irvine.oeis.DirectSequence;
import irvine.oeis.a278.A278222;
import irvine.oeis.a304.A304759;
import irvine.oeis.transform.DirectTransformSequence;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A340381 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A278222(A304759(i)) = A278222(A304759(j)), for all i, j &gt;= 1.
 * @author Gregory Morse
 */
public class A340381 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A340381() {
    super(1, new DirectTransformSequence(1, DirectSequence.create(new A278222()), new A304759()));
  }
}
