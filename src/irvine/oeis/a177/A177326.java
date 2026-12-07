package irvine.oeis.a177;

import irvine.oeis.BoundedStepPermutations;
import irvine.oeis.LambdaSequence;

/**
 * A177326 Number of permutations of n copies of 1..5 with all adjacent differences &lt;= 3 in absolute value.
 * @author Gregory Morse
 */
public class A177326 extends LambdaSequence {

  /** Construct the sequence. */
  public A177326() {
    super(0, n -> BoundedStepPermutations.count(5, Math.toIntExact(n), 3));
  }
}
