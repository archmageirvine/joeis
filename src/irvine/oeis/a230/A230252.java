package irvine.oeis.a230;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.ConvolutionSequence;
import irvine.oeis.LambdaSequence;

/**
 * A230252 Number of ways to write n = x + y (x, y &gt; 0) with 2*x + 1, x^2 + x + 1 and y^2 + y + 1 all prime.
 * @author Gregory Morse
 */
public class A230252 extends ConvolutionSequence {

  /** Construct the sequence. */
  public A230252() {
    super(1, new LambdaSequence(0, k -> k > 0 && Predicates.PRIME.is(2 * k + 1) && Predicates.PRIME.is(k * k + k + 1) ? Z.ONE : Z.ZERO),
      new LambdaSequence(1, k -> Predicates.PRIME.is(k * k + k + 1) ? Z.ONE : Z.ZERO));
  }
}
