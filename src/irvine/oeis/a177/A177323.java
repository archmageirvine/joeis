package irvine.oeis.a177;

import irvine.oeis.BoundedStepPermutations;
import irvine.oeis.LambdaSequence;

/**
 * A177323 Number of permutations of n copies of 1..5 with all adjacent differences &lt;= 2 in absolute value.
 * @author Gregory Morse
 */
public class A177323 extends LambdaSequence {

  /** Construct the sequence. */
  public A177323() {
    super(0, n -> BoundedStepPermutations.count(5, Math.toIntExact(n), 2));
  }
}
