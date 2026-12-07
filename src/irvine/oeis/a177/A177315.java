package irvine.oeis.a177;

import irvine.oeis.BoundedStepPermutations;

/**
 * A177315 Number of permutations of 9 copies of 1..n with all adjacent differences &lt;= 3 in absolute value.
 * @author Gregory Morse
 */
public class A177315 extends BoundedStepPermutations {

  /** Construct the sequence. */
  public A177315() {
    super(9, 3);
  }
}
