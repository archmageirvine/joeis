package irvine.oeis.a177;

import irvine.oeis.BoundedStepPermutations;

/**
 * A177281 Number of permutations of 1..n with all adjacent differences &lt;= 9 in absolute value.
 * @author Gregory Morse
 */
public class A177281 extends BoundedStepPermutations {

  /** Construct the sequence. */
  public A177281() {
    super(1, 9);
  }
}
