package irvine.oeis.a177;

import irvine.oeis.BoundedStepPermutations;
import irvine.oeis.LambdaSequence;

/**
 * A177321 Number of permutations of n copies of 1..9 with all adjacent differences &lt;= 1 in absolute value.
 * @author Gregory Morse
 */
public class A177321 extends LambdaSequence {

  /** Construct the sequence. */
  public A177321() {
    super(0, n -> BoundedStepPermutations.count(9, Math.toIntExact(n), 1));
  }
}
