package irvine.oeis.a227;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.ConvolutionSequence;
import irvine.oeis.LambdaSequence;

/**
 * A227923 Number of ways to write n = x + y (x, y &gt; 0) such that 6*x-1 is a Sophie Germain prime and {6*y-1, 6*y+1} is a twin prime pair.
 * @author Gregory Morse
 */
public class A227923 extends ConvolutionSequence {

  /** Construct the sequence. */
  public A227923() {
    super(1, new LambdaSequence(0, k -> k > 0 && Predicates.PRIME.is(6 * k - 1) && Predicates.PRIME.is(12 * k - 1) ? Z.ONE : Z.ZERO),
      new LambdaSequence(1, k -> Predicates.PRIME.is(6 * k - 1) && Predicates.PRIME.is(6 * k + 1) ? Z.ONE : Z.ZERO));
  }
}
