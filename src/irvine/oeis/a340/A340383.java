package irvine.oeis.a340;

import irvine.oeis.a278.A278222;
import irvine.oeis.a291.A291759;
import irvine.oeis.a304.A304759;
import irvine.oeis.transform.DirectTransformSequence;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A340383 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; f(i) = f(j), where f(n) = [A278222(A304759(n)), A278222(A291759(n))], for all i, j &gt;= 1.
 * @author Gregory Morse
 */
public class A340383 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A340383() {
    super(1, new DirectTransformSequence(1, new A278222(), new A304759()),
      new DirectTransformSequence(1, new A278222(), new A291759()));
  }
}
