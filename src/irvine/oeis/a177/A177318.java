package irvine.oeis.a177;

import irvine.oeis.BoundedStepPermutations;
import irvine.oeis.LambdaSequence;

/**
 * A177318 Number of permutations of n copies of 1..6 with all adjacent differences &lt;= 1 in absolute value.
 * @author Gregory Morse
 */
public class A177318 extends LambdaSequence {

  /** Construct the sequence. */
  public A177318() {
    super(0, n -> BoundedStepPermutations.count(6, Math.toIntExact(n), 1));
  }
}
