package irvine.oeis.a336;

import irvine.oeis.a000.A000203;
import irvine.oeis.a329.A329697;
import irvine.oeis.a331.A331410;
import irvine.oeis.transform.DirectTransformSequence;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A336927 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A335880(sigma(i)) = A335880(sigma(j)), for all i, j &gt;= 1.
 * @author Gregory Morse
 */
public class A336927 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A336927() {
    // Equality of A335880 labels is equality of the two underlying iteration counts.
    super(1, new DirectTransformSequence(1, new A329697(), new A000203()),
      new DirectTransformSequence(1, new A331410(), new A000203()));
  }
}
