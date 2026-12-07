package irvine.oeis.a177;

import irvine.oeis.BoundedStepPermutations;

/**
 * A177314 Number of permutations of 9 copies of 1..n with all adjacent differences &lt;= 2 in absolute value.
 * @author Gregory Morse
 */
public class A177314 extends BoundedStepPermutations {

  /** Construct the sequence. */
  public A177314() {
    super(9, 2);
  }
}
