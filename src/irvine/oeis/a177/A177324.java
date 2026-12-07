package irvine.oeis.a177;

import irvine.oeis.BoundedStepPermutations;
import irvine.oeis.LambdaSequence;

/**
 * A177324 Number of permutations of n copies of 1..6 with all adjacent differences &lt;= 2 in absolute value.
 * @author Gregory Morse
 */
public class A177324 extends LambdaSequence {

  /** Construct the sequence. */
  public A177324() {
    super(0, n -> BoundedStepPermutations.count(6, Math.toIntExact(n), 2));
  }
}
