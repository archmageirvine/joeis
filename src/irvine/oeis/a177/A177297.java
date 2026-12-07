package irvine.oeis.a177;

import irvine.oeis.BoundedStepPermutations;

/**
 * A177297 Number of permutations of 3 copies of 1..n with all adjacent differences &lt;= 7 in absolute value.
 * @author Gregory Morse
 */
public class A177297 extends BoundedStepPermutations {

  /** Construct the sequence. */
  public A177297() {
    super(3, 7);
  }
}
