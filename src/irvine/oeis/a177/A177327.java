package irvine.oeis.a177;

import irvine.oeis.BoundedStepPermutations;
import irvine.oeis.LambdaSequence;

/**
 * A177327 Number of permutations of n copies of 1..6 with all adjacent differences &lt;= 3 in absolute value.
 * @author Gregory Morse
 */
public class A177327 extends LambdaSequence {

  /** Construct the sequence. */
  public A177327() {
    super(0, n -> BoundedStepPermutations.count(6, Math.toIntExact(n), 3));
  }
}
