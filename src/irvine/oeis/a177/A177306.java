package irvine.oeis.a177;

import irvine.oeis.BoundedStepPermutations;

/**
 * A177306 Number of permutations of 6 copies of 1..n with all adjacent differences &lt;= 3 in absolute value.
 * @author Gregory Morse
 */
public class A177306 extends BoundedStepPermutations {

  /** Construct the sequence. */
  public A177306() {
    super(6, 3);
  }
}
