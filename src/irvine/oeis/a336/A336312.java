package irvine.oeis.a336;

import irvine.oeis.a278.A278222;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A336312 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A278222(A336120(i)) = A278222(A336120(j)) for all i, j &gt;= 1.
 * @author Gregory Morse
 */
public class A336312 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A336312() {
    super(1, new SimpleTransformSequence(1, new A336120(), new A278222()::a));
  }
}
