package irvine.oeis.a177;

import irvine.oeis.BoundedStepPermutations;

/**
 * A177285 Number of permutations of 2 copies of 1..n with all adjacent differences &lt;= 4 in absolute value.
 * @author Gregory Morse
 */
public class A177285 extends BoundedStepPermutations {

  /** Construct the sequence. */
  public A177285() {
    super(2, 4);
  }
}
