package irvine.oeis.a336;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a329.A329697;
import irvine.oeis.a331.A331410;
import irvine.oeis.transform.DirectTransformSequence;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A336926 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A335880(1+sigma(i)) = A335880(1+sigma(j)), for all i, j &gt;= 1.
 * @author Gregory Morse
 */
public class A336926 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A336926() {
    // Equality of A335880 labels is equality of the two underlying iteration counts.
    super(1, new DirectTransformSequence(1, new A329697(), new LambdaSequence(1, n -> Functions.SIGMA1.z(n).add(1))),
      new DirectTransformSequence(1, new A331410(), new LambdaSequence(1, n -> Functions.SIGMA1.z(n).add(1))));
  }
}
