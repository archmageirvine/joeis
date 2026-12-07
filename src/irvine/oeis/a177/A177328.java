package irvine.oeis.a177;

import irvine.oeis.BoundedStepPermutations;
import irvine.oeis.LambdaSequence;

/**
 * A177328 Number of permutations of n copies of 1..7 with all adjacent differences &lt;= 3 in absolute value.
 * @author Gregory Morse
 */
public class A177328 extends LambdaSequence {

  /** Construct the sequence. */
  public A177328() {
    super(0, n -> BoundedStepPermutations.count(7, Math.toIntExact(n), 3));
  }
}
