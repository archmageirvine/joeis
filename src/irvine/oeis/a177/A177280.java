package irvine.oeis.a177;

import irvine.oeis.BoundedStepPermutations;

/**
 * A177280 Number of permutations of 1..n with all adjacent differences &lt;= 8 in absolute value.
 * @author Gregory Morse
 */
public class A177280 extends BoundedStepPermutations {

  /** Construct the sequence. */
  public A177280() {
    super(1, 8);
  }
}
