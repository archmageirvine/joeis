package irvine.oeis.a109;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LeastLambdaSequence;

/**
 * A109197 Minimal value of k &gt; 0 such that n^2 + k^2 is semiprime.
 * @author Gregory Morse
 */
public class A109197 extends LeastLambdaSequence {

  protected A109197(final int power) {
    super(0, (n, k) -> Predicates.SEMIPRIME.is(Z.valueOf(n).pow(power).add((long) k * k)), 1, ONE);
  }

  /** Construct the sequence. */
  public A109197() {
    this(2);
  }
}
