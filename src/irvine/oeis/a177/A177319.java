package irvine.oeis.a177;

import irvine.oeis.BoundedStepPermutations;
import irvine.oeis.LambdaSequence;

/**
 * A177319 Number of permutations of n copies of 1..7 with all adjacent differences &lt;= 1 in absolute value.
 * @author Gregory Morse
 */
public class A177319 extends LambdaSequence {

  /** Construct the sequence. */
  public A177319() {
    super(0, n -> BoundedStepPermutations.count(7, Math.toIntExact(n), 1));
  }
}
