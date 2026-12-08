package irvine.oeis.a177;

import irvine.oeis.BoundedStepPermutations;
import irvine.oeis.LambdaSequence;

/**
 * A177320 Number of permutations of n copies of 1..8 with all adjacent differences &lt;= 1 in absolute value.
 * @author Gregory Morse
 */
public class A177320 extends LambdaSequence {

  /** Construct the sequence. */
  public A177320() {
    super(0, n -> BoundedStepPermutations.count(8, Math.toIntExact(n), 1));
  }
}
